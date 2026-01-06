package com.codingshuttle.karnigam.learnspringboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearnspringbootApplication implements CommandLineRunner {

    @Autowired
    PaymentService pS;
	public static void main(String[] args) {
		SpringApplication.run(LearnspringbootApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        pS.pay();
    }
}
