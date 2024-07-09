package com.batman.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.Setting;
//http://localhost:5601/app/management/data/index_management
//docker run  --name kibana --net elastic-net -p 5601:5601 docker.elastic.co/kibana/kibana:8.2.2
//https://medium.com/@milosbiljanovic/springboot-autocomplete-with-elasticsearch-11ea95d5885

import lombok.Getter;
import lombok.Setter;

@Document(indexName = "users")
@Setting(settingPath = "es-config/elastic-analyzer.json",shards = 3,replicas = 1,sortFields = {"id"})
@Getter
@Setter
public class User {
    @Id
    private String id;
    private String firstName;
    private String lastName;

    @Field(type = FieldType.Text, analyzer = "autocomplete_index", searchAnalyzer = "autocomplete_search")
    //Analyzer Will Be applied while indexing and the search analyzer is used while searching
    private String country;
}
