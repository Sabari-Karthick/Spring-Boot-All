package com.batman.configration;

import org.apache.http.HttpHost;
import org.elasticsearch.client.RestClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchTemplate;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.json.jackson.JacksonJsonpMapper;
import co.elastic.clients.transport.rest_client.RestClientTransport;

@Configuration
@EnableElasticsearchRepositories(basePackages = "com.batman.repository")
public class AppConfig {

	@Bean
	RestClient restClient() {
		return RestClient.builder(new HttpHost("localhost", 9200)).build();
	}

	@Bean
	ElasticsearchClient elasticsearchClient(RestClient restClient) {
		RestClientTransport transport = new RestClientTransport(restClient, new JacksonJsonpMapper());

		return new ElasticsearchClient(transport);
	}

	@Bean(name = {"elasticsearchTemplate"})
	ElasticsearchOperations elasticsearchOperations(ElasticsearchClient elasticsearchClient) {
		return new ElasticsearchTemplate(elasticsearchClient);
	}
}
