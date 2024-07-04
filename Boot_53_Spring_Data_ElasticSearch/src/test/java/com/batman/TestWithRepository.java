package com.batman;

import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.mapping.IndexCoordinates;
import org.springframework.data.elasticsearch.core.query.Query;
import org.springframework.test.context.TestPropertySource;

import com.batman.configration.AppConfig;
import com.batman.model.Article;
import com.batman.model.Author;
import com.batman.repository.ArticleRepository;

import co.elastic.clients.elasticsearch._types.query_dsl.Operator;
import lombok.extern.slf4j.Slf4j;

@SpringBootTest(classes = { TestWithRepository.class, AppConfig.class })
@TestPropertySource(locations = "classpath:application.properties")
@Slf4j
@Disabled
public class TestWithRepository {

	@Autowired
	private ElasticsearchOperations elasticsearchOperations;

	@Autowired
	private ArticleRepository articleRepository;

	private final Author johnSmith = new Author("John Smith");
	private final Author johnDoe = new Author("John Doe");

	@BeforeEach
	public void before() {
		Article article = new Article("Spring Data Elasticsearch",asList(johnSmith, johnDoe),new String[] { "elasticsearch", "spring data" });
		articleRepository.save(article);

		article = new Article("Search engines",asList(johnDoe),new String[] { "search engines", "tutorial" });
		articleRepository.save(article);

		article = new Article("Second Article About Elasticsearch",asList(johnSmith),new String[] { "elasticsearch", "spring data" });
		articleRepository.save(article);

		article = new Article("Elasticsearch Tutorial",asList(johnDoe),new String[] { "elasticsearch" });
		articleRepository.save(article);
	}

	@AfterEach
	public void after() {
		log.info("Clearing All Recordes.....");
		articleRepository.deleteAll();
	}

	@Test
	public void givenArticleService_whenSaveArticle_thenIdIsAssigned() {
		final List<Author> authors = asList(new Author("John Smith"), johnDoe);
//		elasticsearchOperations.indexOps(Article.class).create();//UncategorizedElasticsearchException
		// -> already exists
		Article article = new Article("Making Search Elastic",authors,new String[] {});

		article = articleRepository.save(article);
		log.info("Indexed :: " + article.getId());
		assertNotNull(article.getId());
	}

	@Test
	public void givenPersistedArticles_whenSearchByAuthorsName_thenRightFound() {
		final Page<Article> articleByAuthorName = articleRepository.findByAuthorsName(johnSmith.getName(),
				PageRequest.of(0, 10));
		log.info("Fetching Article With Author Name");
		assertEquals(2L, articleByAuthorName.getTotalElements());
	}

	@Test
	public void givenCustomQuery_whenSearchByAuthorsName_thenArticleIsFound() {
		
		final Page<Article> articleByAuthorName = articleRepository.findByAuthorsNameUsingCustomQuery("Smith",
				PageRequest.of(0, 10));
		assertEquals(2L, articleByAuthorName.getTotalElements());
	}

	
	@Test
    public void givenTagFilterQuery_whenSearchByTag_thenArticleIsFound() {
        final Page<Article> articleByAuthorName = articleRepository.findByFilteredTagQuery("elasticsearch", PageRequest.of(0, 10));
        assertEquals(3L, articleByAuthorName.getTotalElements());
    }
	
    @Test
    public void givenTagFilterQuery_whenSearchByAuthorsName_thenArticleIsFound() {
    	//for the search with just DO** use Edge n-gram Analyzer
        final Page<Article> articleByAuthorName = articleRepository.findByAuthorsNameAndFilteredTagQuery("Doe", "elasticsearch", PageRequest.of(0, 10));
        assertEquals(2L, articleByAuthorName.getTotalElements());
    }
    
    @Test
    public void givenPersistedArticles_whenUseRegexQuery_thenRightArticlesFound() {

       Query searchQuery = NativeQuery.builder().withFilter(f -> f.regexp(r ->r.field("title").value(".*da.*"))).build();
         
        
        SearchHits<Article> articles = elasticsearchOperations.search(searchQuery, Article.class, IndexCoordinates.of("blog"));
        assertEquals(1, articles.getTotalHits());
    }
    
    @Test
    public void givenSavedDoc_whenTitleUpdated_thenCouldFindByUpdatedTitle() {
        final Query searchQuery = NativeQuery.builder().withQuery(q -> q.fuzzy(f ->f.field("title").value("serch"))).build();//fuzzy is to find with mis-spelled also
        final SearchHits<Article> articles = elasticsearchOperations.search(searchQuery, Article.class, IndexCoordinates.of("blog"));
        assertEquals(1, articles.getTotalHits());//It wont match regrex

        final Article article = articles.getSearchHit(0)
            .getContent();
        final String newTitle = "Getting started with Search Engines";
        article.setTitle(newTitle);
        articleRepository.save(article);

        assertEquals(newTitle, articleRepository.findById(article.getId())
            .get()
            .getTitle());
    }
    @Test
    public void givenSavedDoc_whenDelete_thenRemovedFromIndex() {
        final String articleTitle = "Spring Data Elasticsearch";
        final Query searchQuery =  NativeQuery.builder().withQuery(q -> q.match(m -> m.field("title").query(articleTitle).minimumShouldMatch("75%")))
            .build();
        final SearchHits<Article> articles = elasticsearchOperations.search(searchQuery, Article.class, IndexCoordinates.of("blog"));

        assertEquals(1, articles.getTotalHits());
        final long count = articleRepository.count();

        articleRepository.delete(articles.getSearchHit(0)
            .getContent());

        assertEquals(count - 1, articleRepository.count());
    }
    
    @Test
    public void givenSavedDoc_whenOneTermMatches_thenFindByTitle() {
        
        final Query searchQuery = NativeQuery.builder().withQuery(q -> q.match(m -> m.field("title").query("Search engines").operator(Operator.And))).build();
        //Default Operator is OR // Here the title must contain both the things
        final SearchHits<Article> articles = elasticsearchOperations.search(searchQuery, Article.class, IndexCoordinates.of("blog"));
        assertEquals(1, articles.getTotalHits());
    }
    
}
