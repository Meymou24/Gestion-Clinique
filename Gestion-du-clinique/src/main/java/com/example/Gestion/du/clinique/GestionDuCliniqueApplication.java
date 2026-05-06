package com.example.Gestion.du.clinique;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication
@EntityScan("com.example.Gestion.du.clinique")
@EnableJpaRepositories("com.example.Gestion.du.clinique")
public class GestionDuCliniqueApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionDuCliniqueApplication.class, args);
	}

}
