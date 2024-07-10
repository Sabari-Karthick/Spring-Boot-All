package com.batman;

import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.elasticsearch.ResourceAlreadyExistsException;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;

import com.batman.configration.AppConfig;
import com.batman.model.Article;
import com.batman.model.Author;
import com.github.slugify.Slugify;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.ElasticsearchException;
import co.elastic.clients.elasticsearch._types.Refresh;
import co.elastic.clients.elasticsearch._types.aggregations.Aggregation;
import co.elastic.clients.elasticsearch._types.aggregations.MultiBucketBase;
import co.elastic.clients.elasticsearch.core.IndexRequest;
import co.elastic.clients.elasticsearch.core.IndexResponse;
import co.elastic.clients.elasticsearch.core.SearchRequest;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Hit;
import co.elastic.clients.elasticsearch.indices.CreateIndexRequest;
import lombok.extern.slf4j.Slf4j;

@SpringBootTest(classes = { TestWithEsClient.class, AppConfig.class })
//@TestPropertySource(locations = "classpath:application.properties")
@Slf4j
@TestInstance(Lifecycle.PER_CLASS)
public class TestWithEsClient {

	@Autowired
	private ElasticsearchClient elasticsearchClient;

	@Value("classpath:mapping/mapping.json")
	private Resource mappingJson;

	private final Author johnSmith = new Author("Author 1");
	private final Author johnDoe = new Author("Author 2");

	private final String INDEXNAME = "articless";
//In Elasticsearch, the score is a numerical value that represents the relevance of a document to a search query, indicating how well the document matches the query criteria.
	final Article article1 = new Article("Spring Data Elasticsearch", asList(johnSmith, johnDoe),
			new String[] { "elasticsearch", "spring data" });
	final Article article2 = new Article("Search engines", asList(johnDoe),
			new String[] { "search engines", "tutorial" });
	final Article article3 = new Article("Second Article About Elasticsearch", asList(johnSmith),
			new String[] { "elasticsearch", "spring data" });
	final Article article4 = new Article("Elasticsearch Tutorial", asList(johnDoe), new String[] { "elasticsearch" });

//	@BeforeAll
	public void init() {
		try {
			InputStream mappingJSON = mappingJson.getInputStream();
			CreateIndexRequest request = CreateIndexRequest.of(r -> r.index(INDEXNAME).withJson(mappingJSON));
			elasticsearchClient.indices().create(request);
			
		} catch (Exception e) {
			log.error(e.getMessage());
		}
	}

	@Test
	@Disabled
	public void givenArticleService_whenSaveArticle_thenIdIsAssigned() throws ElasticsearchException, IOException {
		final List<Author> authors = asList(johnSmith, johnDoe);
		Article article = new Article("art 3412", authors, new String[] { "Tag 1", "Tag 2" });
		article.setId(generateAndCheckSlug(article.getTitle()));

		IndexRequest<Article> articleReq = IndexRequest
				.of(r -> r.index(INDEXNAME).refresh(Refresh.WaitFor).document(article).id("id1234"));// if same index  is indexed again meansit will getupdated
		// Refresh.WaitFor option you can set in an Elasticsearch request to ensure that
		// the data is immediately visible for search operations after the request
		// completes.
		// not recomended
		IndexResponse indexResponse = elasticsearchClient.index(articleReq);
		log.info("Indexed :: " + indexResponse.index() + "  Index ID :: " + indexResponse.id());
		log.info("Response Result :: " + indexResponse.result().name());// Created
		assertNotNull(article.getId());
		// elasticsearchClient.delete(d -> d.index(ARTICLES).id(indexResponse.id()));
	}

	@Test
	public void givenArticleService_whenSaveArticleTwice_then_throw_Exception() {
		final List<Author> authors = asList(johnSmith, johnDoe);
		Article article = new Article("art 3412", authors, new String[] { "Tag 1", "Tag 2" });
		assertThrows(ResourceAlreadyExistsException.class, () -> generateAndCheckSlug(article.getTitle()));
	}
	
	@Test
    void givenFullTitle_whenRunMatchQuery_thenDocIsFound() throws ElasticsearchException, IOException {
		SearchRequest searchRequest = SearchRequest.of(s -> s.index(INDEXNAME).aggregations("author_aggreagation",Aggregation.of(a -> a.terms(t -> t.field("authors.name.keyword")))));//Terms aggregation is used to group documents by a specific field.
//		SearchRequest searchRequest2 = SearchRequest.of(s -> s.index(INDEXNAME).aggregations("author_aggreagation",Aggregation.of(a -> a.avg(a -> a.field()) )));//for avg the field value must be numeric
		SearchResponse<Article> searchResponse = elasticsearchClient.search(searchRequest, Article.class);
	    List<Hit<Article>> hits = searchResponse.hits().hits();
	    List<Article> list = hits.stream().map(Hit::source).toList();
	    list.forEach(System.out::println);
	    Map<String,Long> collect = searchResponse.aggregations().get("author_aggreagation").sterms().buckets().array().stream().collect(Collectors.toMap(bucket -> bucket.key()
	            .stringValue(), MultiBucketBase::docCount));
	    for (Map.Entry<String, Long> entry : collect.entrySet()) {
			String key = entry.getKey();
			Long val = entry.getValue();
			System.out.println(key+".."+val);
		}
	}

	private String generateAndCheckSlug(String title) throws IOException {// the bool clause is useful when you want to
																			// combine multiple(boolean) criteria,
																			// mustmust_not,filter ,should
		String slug = Slugify.builder().build().slugify(title);
		log.info("ID created ...." + slug);
		if (Objects.nonNull(findArticleBySlug(slug))) {
			throw new ResourceAlreadyExistsException("Article Id already exists, please change the title");
		}
		return slug;
	}

	private Article findArticleBySlug(String id) throws IOException {
		log.info("Finding Article With Slug.... " + id);
		SearchRequest request = SearchRequest
				.of(s -> s.index(INDEXNAME).query(q -> q.term(t -> t.field("id.keyword").value(id))));
		SearchResponse<Article> getArticle = elasticsearchClient.search(request, Article.class);

		if (getArticle.hits().hits().isEmpty()) {
			return null;
		}
		log.info("Document Already Exist......");
		return getArticle.hits().hits().get(0).source();
	}

}
