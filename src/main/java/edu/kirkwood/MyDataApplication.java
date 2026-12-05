package edu.kirkwood;

import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import edu.kirkwood.dao.MonsterDAO;
import edu.kirkwood.dao.sql.SQLMonsterDAO;
import edu.kirkwood.model.Monster;
import edu.kirkwood.model.sql.MonsterEntity;

@SpringBootApplication
public class MyDataApplication {
    public static void main(String[] args) {
        SpringApplication.run(MyDataApplication.class, args);
    }

    @Bean
    CommandLineRunner run(MonsterDAO jsonDAO, SQLMonsterDAO sqlDAO) {
        return args -> {
            String index = "goblin";

            Optional<MonsterEntity> cached = sqlDAO.findByIndex(index);
            if (cached.isPresent()) {
                MonsterEntity m = cached.get();
                System.out.println("From database: " + m.getName() + " | CR " + m.getChallengeRating() + " | XP " + m.getXp());
                return;
            }

            Optional<Monster> fetched = jsonDAO.getMonsterByIndex(index);
            if (fetched.isEmpty()) {
                System.out.println("No monster found for " + index);
            } else {
                MonsterEntity saved = sqlDAO.save(fetched.get());
                System.out.println("From API, now saved: " + saved.getName() + " | XP " + saved.getXp());
            }
        };
    }
}
