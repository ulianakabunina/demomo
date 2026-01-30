package com.example.demo;

import com.example.demo.dto.Message;
import com.example.demo.dto.Person;
import com.example.demo.repository.MessageRepository;
import com.example.demo.repository.PersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootApplication
public class DemomoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemomoApplication.class, args);
	}

	@Bean
	CommandLineRunner init(PersonRepository personRepo,
						   MessageRepository messageRepo) {

		return args -> {

			personRepo.save(new Person(
					"Дуров",
					"Павел",
					"Валерьевич",
					LocalDate.of(1984,10,10)
			));

			personRepo.save(new Person(
					"Маск",
					"Илон",
					"Риф",
					LocalDate.of(1971, 6,28)
			));

			messageRepo.save(new Message(
					"Голодуха",
					"Объявляем голодуху",
					LocalDateTime.now()
			));

			messageRepo.save(new Message(
					"ОБЭД",
					"Все идем кушать",
					LocalDateTime.now()
			));
		};
	}
}