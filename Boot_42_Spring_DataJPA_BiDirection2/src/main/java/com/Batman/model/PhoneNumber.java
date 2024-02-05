package com.Batman.model;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


@Entity
@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name = "pn2")
public class PhoneNumber {
  
	 

		@Override
	public String toString() {
		return "PhoneNumber [contactID=" + contactID + ", phoneNo=" + phoneNo +"]";
	}

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long contactID;
	    @NonNull
	    private Long phoneNo;
	    
	    @ManyToOne(targetEntity = Person.class,cascade = CascadeType.ALL)
	    private Person person;
	
}
