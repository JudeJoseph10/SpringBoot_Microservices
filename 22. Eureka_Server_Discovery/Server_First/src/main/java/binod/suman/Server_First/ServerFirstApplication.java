package binod.suman.Server_First;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
@EnableEurekaClient
public class ServerFirstApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServerFirstApplication.class, args);
	}

}
