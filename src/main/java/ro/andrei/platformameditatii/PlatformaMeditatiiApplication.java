package ro.andrei.platformameditatii;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// main entry point for the spring boot application
@SpringBootApplication
public class PlatformaMeditatiiApplication {

    // starts the application and initializes the spring context
    public static void main(String[] args) {
        SpringApplication.run(PlatformaMeditatiiApplication.class, args);
    }

}