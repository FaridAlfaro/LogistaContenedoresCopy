package utn.grupo91.empresaTransporte.app;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;


@SpringBootApplication
@EnableDiscoveryClient
public class CamionesApplication {

    public static void main(String[] args) {
        SpringApplication.run(CamionesApplication.class, args);
    }

}
