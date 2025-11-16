package com.microservice.eureka;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
	"spring.cloud.config.enabled=false",
	"eureka.client.enabled=false",
	"eureka.client.register-with-eureka=false",
	"spring.cloud.discovery.enabled=false"
})
class MicroserviceEurekaApplicationTests {

	@Test
	void contextLoads() {
	}

}
