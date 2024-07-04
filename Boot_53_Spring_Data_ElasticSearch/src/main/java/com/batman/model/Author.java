package com.batman.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//https://learncsdesigns.medium.com/demystifying-elasticsearch-understanding-nodes-clusters-shards-and-indices-part-2-c1835e1e061e
//https://www.baeldung.com/java-elasticsearch#:~:text=Elasticsearch%20has%20a%20unique%20way,table%20in%20a%20traditional%20database.
//https://www.baeldung.com/spring-data-elasticsearch-tutorial
//https://www.baeldung.com/spring-data-elasticsearch-queries
//https://github.com/eugenp/tutorials/blob/master/persistence-modules/spring-data-elasticsearch/src/test/java/com/baeldung/spring/data/es/ElasticSearchManualTest.java
//https://github.com/ivangfr/springboot-elasticsearch-thymeleaf/blob/master/product-api/src/main/java/com/ivanfranchin/productapi/rest/ProductController.java
//https://github.com/elastic/elasticsearch-java/blob/8.14/examples/realworld-app/rw-database/src/main/java/realworld/db/ElasticClient.java
//https://docs.spring.io/spring-data/elasticsearch/reference/elasticsearch/repositories/elasticsearch-repository-queries.html


//docker run -p 9200:9200 -d --name elasticsearch --network elastic-net  -e "discovery.type=single-node" -e "xpack.security.enabled=false"   -e "xpack.license.self_generated.type=trial"   docker.elastic.co/elasticsearch/elasticsearch:8.14.1


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Author {
   private String name;
}
