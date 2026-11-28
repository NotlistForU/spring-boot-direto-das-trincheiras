package academy.devdojo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Arrays;

@SpringBootApplication
@ComponentScan(basePackages = {"outside.academy.devdojo", "academy.devdojo"})
public class AnimeServiceApplication {

	public static void main(String[] args) {


		var applicationContent = SpringApplication.run(AnimeServiceApplication.class, args);
		Arrays.stream(applicationContent.getBeanDefinitionNames())
				.forEach(System.out::println);
	}

}
