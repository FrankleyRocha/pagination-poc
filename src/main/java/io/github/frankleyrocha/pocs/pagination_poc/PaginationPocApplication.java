package io.github.frankleyrocha.pocs.pagination_poc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class PaginationPocApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaginationPocApplication.class, args);
	}

}
