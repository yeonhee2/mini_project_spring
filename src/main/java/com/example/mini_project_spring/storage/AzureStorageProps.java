package com.example.mini_project_spring.storage;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;
import lombok.Setter;

@Configuration
@ConfigurationProperties(prefix = "azure.storage")
@Getter @Setter
public class AzureStorageProps {
	
	private String connectionString;
    private String container;
    private String basePath;
}
