package com.Batman.model;

import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Table(name = "persooooon")
public class Person {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY )
	private Integer id;
    
    @NonNull
    private String name;
    
    @OneToMany(targetEntity = PhoneNumber.class,cascade = CascadeType.ALL)
    @JoinColumn(name = "Person_ID",referencedColumnName = "id")
    private Set<PhoneNumber> contacts;
	
}
