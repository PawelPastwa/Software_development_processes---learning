package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		System.out.println("Start application");
		System.out.println("Arka gdynia panna lekkich obyczajów świnia");
		SpringApplication.run(DemoApplication.class, args);
		System.out.println("Flanki, flanki, flanki, flanki, flanki, sialalala, sialalala, sialalalalalala");
		System.out.println(new Date());
	}


}
