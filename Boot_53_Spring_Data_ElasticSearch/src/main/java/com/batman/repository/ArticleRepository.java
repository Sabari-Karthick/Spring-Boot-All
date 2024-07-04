package com.batman.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import com.batman.model.Article;

public interface ArticleRepository extends ElasticsearchRepository<Article, String> {
	Page<Article> findByAuthorsName(String name, Pageable pageable);//it is similar to JPA Proxy class will create the query

	@Query("{\"bool\": {\"must\": [{\"match\": {\"authors.name\": \"?0\"}}]}}")
	//must -> is similar to AND // match-> to compare the specified value 
	Page<Article> findByAuthorsNameUsingCustomQuery(String name, Pageable pageable);
	

    @Query("{\"bool\": {\"must\": {\"match_all\": {}}, \"filter\": {\"term\": {\"tags\": \"?0\" }}}}")
    //"filter": Applies additional criteria to filter the results without affecting the relevance score. 
    //The term query here specifies that the tags field must match the given tag.
    Page<Article> findByFilteredTagQuery(String tag, Pageable pageable);

    @Query("{\"bool\": {\"must\": {\"match\": {\"authors.name\": {\"query\":\"?0\",\"minimum_should_match\":\"75%\",\"fuzziness\":\"AUTO\"}}}, \"filter\": {\"term\": {\"tags\": \"?1\" }}}}")
    Page<Article> findByAuthorsNameAndFilteredTagQuery(String name, String tag, Pageable pageable);
}
