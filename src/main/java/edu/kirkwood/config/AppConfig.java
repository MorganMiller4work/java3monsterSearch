package edu.kirkwood.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import edu.kirkwood.dao.MonsterDAO;
import edu.kirkwood.dao.json.JsonMonsterDAO;

@Configuration
public class AppConfig {

    @Bean
    public MonsterDAO monsterDAO(
            @Value("${dnd.api.base-url}") String baseUrl,
            @Value("${dnd.api.version-path}") String versionPath,
            @Value("${dnd.api.image-base-url}") String imageBaseUrl) {
        return new JsonMonsterDAO(baseUrl + versionPath, imageBaseUrl);
    }
}
