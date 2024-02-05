package com.Batman.model;

import java.util.Set;

import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Table;

import lombok.Data;

@Table(name = "SECURITY_USERS")
@Entity
@Data
public class UserDetails {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private Integer uid;
	@Column(length = 20, unique = true, nullable = false)
	private String uname;
	@Column(length = 100,  nullable = false)
	private String pwd;
	@Column(length = 100, unique = true, nullable = false)
	private String email;
	private boolean status = true;
	@ElementCollection(fetch = FetchType.EAGER) // by default it is lazy
	@CollectionTable(name = "SECURITY_ROLES", joinColumns = @JoinColumn(name = "USER_ID", referencedColumnName = "uid"))
	@Column(name = "role")

	private Set<String> roles;
	
	
	
	
	
}