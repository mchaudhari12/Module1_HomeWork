package com.coding.cakeBaker;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CakeBakerApplication implements CommandLineRunner {

	final BakeCake bakeCake;

	public CakeBakerApplication(BakeCake bakeCake){
		this.bakeCake = bakeCake;
	}

	public static void main(String[] args) {
		SpringApplication.run(CakeBakerApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {
			bakeCake.makeCake();
	}
}
