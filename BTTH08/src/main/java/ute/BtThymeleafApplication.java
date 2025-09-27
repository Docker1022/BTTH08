package ute;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = { "ute"})
public class BtThymeleafApplication {

	public static void main(String[] args) {
		SpringApplication.run(BtThymeleafApplication.class, args);
	}

}
