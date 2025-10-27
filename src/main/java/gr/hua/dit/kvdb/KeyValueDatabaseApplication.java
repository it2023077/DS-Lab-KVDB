package gr.hua.dit.kvdb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KeyValueDatabaseApplication {
    // http://localhost:8080
	public static void main(String[] args) {
		SpringApplication.run(KeyValueDatabaseApplication.class, args);
	}

}
