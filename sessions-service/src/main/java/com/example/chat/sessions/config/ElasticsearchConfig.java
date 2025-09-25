package com.example.chat.sessions.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.client.ClientConfiguration;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchConfiguration;

import java.time.Duration;

@Configuration
public class ElasticsearchConfig extends ElasticsearchConfiguration {

    @Value("${spring.elasticsearch.uris:localhost:9200}")
    private String uris;

    @Value("${spring.elasticsearch.username:}")
    private String username;

    @Value("${spring.elasticsearch.password:}")
    private String password;

    @Override
    public ClientConfiguration clientConfiguration() {
        var builder = ClientConfiguration.builder()
                .connectedTo(parseHosts(uris))
                .withConnectTimeout(Duration.ofSeconds(5))
                .withSocketTimeout(Duration.ofSeconds(30));

        if (username != null && !username.isBlank()) {
            builder = builder.withBasicAuth(username, password);
        }

        // If using HTTPS and truststore is set up, uncomment:
        // builder = builder.usingSsl();

        return builder.build();
    }

    private String[] parseHosts(String value) {
        return value.replace("https://", "")
                .replace("http://", "")
                .split("\\s*,\\s*");
    }
}
