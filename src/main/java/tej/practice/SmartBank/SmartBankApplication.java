package tej.practice.SmartBank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.context.reactive.ConfigurableReactiveWebApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SmartBankApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SmartBankApplication.class, args);

	}

}
