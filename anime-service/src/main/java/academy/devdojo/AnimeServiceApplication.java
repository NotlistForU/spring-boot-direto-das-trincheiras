package academy.devdojo;

import academy.devdojo.domain.Anime;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Arrays;

@SpringBootApplication
@ComponentScan(basePackages = {"outside.academy.devdojo", "academy.devdojo"})
public class AnimeServiceApplication {

	public static void main(String[] args) {

		SpringApplication.run(AnimeServiceApplication.class, args);
	}

}
