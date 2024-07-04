package com.batman.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.InnerField;
import org.springframework.data.elasticsearch.annotations.MultiField;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;



//All stored string fields are, by default, processed by an analyzer. 
//An analyzer consists of one tokenizer and several token filters, and is usually preceded by one or more character filters.



@RequiredArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Document(indexName = "blog")
public class Article {

	@Id
	private String id;

	@NonNull
	@MultiField   //@MultiField annotation to tell Spring Data that we would like this field to be indexed in several ways. 
	(mainField = @Field(type = FieldType.Text,fielddata = true),//The main field will use the name title and will be analyzed according to the rules described above.
	otherFields = 
	@InnerField// @InnerField, which describes an additional indexing of the title field. 
	(type = FieldType.Keyword,suffix = "verbatim"))//FieldType.keyword to indicate that we do not want to use an analyzer when performing the additional indexing of the field, and that this value should be stored using a nested field with the suffix verbatim.
	private String title;

	@NonNull
	@Field(type = FieldType.Nested,includeInParent = true)
	//This allows us to define the Author class separately, 
	//but still have the individual instances of author embedded in an Article document when it’s indexed in Elasticsearch.
	private List<Author> authors;

	@Field(type = FieldType.Keyword)
	@NonNull
	private String[] tags;
}
