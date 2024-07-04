package com.batman;

import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

import org.elasticsearch.ResourceAlreadyExistsException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.batman.configration.AppConfig;
import com.batman.model.Article;
import com.batman.model.Author;
import com.github.slugify.Slugify;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.ElasticsearchException;
import co.elastic.clients.elasticsearch._types.Refresh;
import co.elastic.clients.elasticsearch.core.IndexRequest;
import co.elastic.clients.elasticsearch.core.IndexResponse;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import lombok.extern.slf4j.Slf4j;

@SpringBootTest(classes = { TestWithEsClient.class, AppConfig.class })
//@TestPropertySource(locations = "classpath:application.properties")
@Slf4j
public class TestWithEsClient {

	@Autowired
	private ElasticsearchClient elasticsearchClient;

	private final Author johnSmith = new Author("John Smith");
	private final Author johnDoe = new Author("John Doe");
	
	private final String ARTICLES = "articles";
	
	final Article article1 = new Article("Spring Data Elasticsearch", asList(johnSmith, johnDoe),
			new String[] { "elasticsearch", "spring data" });
	final Article article2 = new Article("Search engines", asList(johnDoe),
			new String[] { "search engines", "tutorial" });
	final Article article3 = new Article("Second Article About Elasticsearch", asList(johnSmith),
			new String[] { "elasticsearch", "spring data" });
	final Article article4 = new Article("Elasticsearch Tutorial", asList(johnDoe), new String[] { "elasticsearch" });


	
	
	@Test
	public void givenArticleService_whenSaveArticle_thenIdIsAssigned() throws ElasticsearchException, IOException {
		final List<Author> authors = asList(johnSmith, johnDoe);
		Article article = new Article("Making Search With ElasticS", authors, new String[] {});
		article.setId(generateAndCheckSlug(article.getTitle()));
		IndexRequest<Article> articleReq = IndexRequest.of(r -> r.index(ARTICLES).refresh(Refresh.WaitFor).document(article));
		// Refresh.WaitFor option you can set in an Elasticsearch request to ensure that the data is immediately visible for search operations after the request completes.
		//not recomended
		IndexResponse indexResponse = elasticsearchClient.index(articleReq);
		log.info("Indexed :: " + indexResponse.index() + "Index ID :: "+indexResponse.id());
		log.info("Response Result :: "+indexResponse.result().name());//Created
		assertNotNull(article.getId());
		elasticsearchClient.delete(d -> d.index(ARTICLES).id(indexResponse.id()));
	}
	
	@Test
	public void givenArticleService_whenSaveArticleTwice_then_throw_Exception(){
		final List<Author> authors = asList(johnSmith, johnDoe);
		Article article = new Article("Making Search With ElasticS", authors, new String[] {});
        assertThrows(ResourceAlreadyExistsException.class,() -> generateAndCheckSlug(article.getTitle()));
	}
	
	  private String generateAndCheckSlug(String title) throws IOException {
	        String slug = Slugify.builder().build().slugify(title);
	        log.info("ID created ...."+slug);
	        if (Objects.nonNull(findArticleBySlug(slug))) {
	            throw new ResourceAlreadyExistsException("Article slug already exists, please change the title");
	        }
	        return slug;
	    }
	  private Article findArticleBySlug(String slug) throws IOException {
            log.info("Finding Article With Slug.... " + slug);
	        SearchResponse<Article> getArticle = elasticsearchClient.search(ss -> ss
	                .index(ARTICLES)
	                .query(q -> q
	                    .term(t -> t
	                        .field("id.keyword")//keyword is used for exact match
	                        .value(slug)))
	            , Article.class);

	        if (getArticle.hits().hits().isEmpty()) {
	            return null;
	        }
	        log.info("Document Already Exist......");
	     return  getArticle.hits().hits().get(0).source();
	    }


}
