package com.Batman.model;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name = "pn")
public class PhoneNumber {
  
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long contactID;
	    @NonNull
	    private Long phoneNo;
	    
	    @ManyToOne(targetEntity = Person.class,cascade = CascadeType.ALL)
	    @JoinColumn(name = "Person_ID",referencedColumnName = "id")
	    private Person person;
	
}
