package br.com.tgercontrol;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class TgerControlApplication {

    public static void main(String[] args) {
        SpringApplication.run(TgerControlApplication.class, args);
    }
}
