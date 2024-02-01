package com.batman.comp;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "com.batman")
public class Employee {
private String name;
private Company company;
private Set<String> projectCodes;
private Map<String, String> projectDeliveryDates;
public Map<String, String> getProjectDeliveryDates() {
	return projectDeliveryDates;
}
public void setProjectDeliveryDates(Map<String, String> projectDeliveryDates) {
	this.projectDeliveryDates = projectDeliveryDates;
}
public Set<String> getProjectCodes() {
	return projectCodes;
}
public void setProjectCodes(Set<String> projectCodes) {
	this.projectCodes = projectCodes;
}
@Autowired
private LocalDateTime dateTime;
@Autowired
private Project project;
@Override
public String toString() {
	return "Employee [name=" + name + ", company=" + company + ", projectCodes=" + projectCodes
			+ ", projectDeliveryDates=" + projectDeliveryDates + ", dateTime=" + dateTime + ", project=" + project
			+ "]";
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public Company getCompany() {
	return company;
}
public void setCompany(Company company) {
	this.company = company;
}

}
