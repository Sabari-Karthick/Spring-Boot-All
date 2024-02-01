package com.batman.comp;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
@Component
@ConfigurationProperties(prefix = "com.project")
public class Project {
private String id;
private List<String> projects;
private Integer totalWorth;
public String getId() {
	return id;
}
public void setId(String id) {
	this.id = id;
}
public List<String> getProjects() {
	return projects;
}
public void setProjects(List<String> projects) {
	this.projects = projects;
}
public Integer getTotalWorth() {
	return totalWorth;
}
public void setTotalWorth(Integer totalWorth) {
	this.totalWorth = totalWorth;
}
@Override
public String toString() {
	return "Project [id=" + id + ", projects=" + projects + ", totalWorth=" + totalWorth + "]";
}
}
