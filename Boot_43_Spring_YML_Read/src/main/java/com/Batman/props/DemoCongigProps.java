package com.Batman.props;

import java.util.HashMap;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@ConfigurationProperties(prefix = "demo")
@Data
@EnableConfigurationProperties
@Configuration
public class DemoCongigProps {

	HashMap<String, String> properties = new HashMap<>();	
}
