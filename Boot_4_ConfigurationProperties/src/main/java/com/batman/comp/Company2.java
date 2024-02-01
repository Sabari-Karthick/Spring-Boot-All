package com.batman.comp;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "com.batman1")//it use setter to insert the value//keys in properties file and property names should match
public class Company2 {
	private String name;
	private String type;
	private String loc;

	@Override
	public String toString() {
		return "Company [name=" + name + ", type=" + type + ", loc=" + loc + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getLoc() {
		return loc;
	}

	public void setLoc(String loc) {
		this.loc = loc;
	}

}
