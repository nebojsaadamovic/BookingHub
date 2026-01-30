package com.fortress.BookingHub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
//@EnableScheduling
public class BookingHubApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookingHubApplication.class, args);
	}

}
