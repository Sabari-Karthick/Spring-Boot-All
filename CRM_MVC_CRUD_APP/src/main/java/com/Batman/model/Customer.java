package com.Batman.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document
@Data
public class Customer {
	  @Id
	  private String id;
	  private String firstName;
	  private String lastName;
	  @Indexed(unique = true)
	  private String email;
}
