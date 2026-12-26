package pl.spros;

import org.springframework.boot.SpringApplication;

public class TestSprosBackendApplication {

	public static void main(String[] args) {
		SpringApplication.from(SprosBackendApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
