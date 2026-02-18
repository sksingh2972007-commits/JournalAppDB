package net.engineering.JornalApp;

import org.apache.catalina.users.DataSourceUserDatabaseFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@EnableScheduling
public class JornalAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(JornalAppApplication.class, args);
	}



//	controller --->> service ---> repository  --->entity -->database

	@Bean
	public RestTemplate restTemplate(){
		return new RestTemplate();
	}
}
