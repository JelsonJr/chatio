package br.com.jelsonjr.chatio;

import org.springframework.boot.SpringApplication;

public class TestChatioApplication {

	public static void main(String[] args) {
		SpringApplication.from(ChatioApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
