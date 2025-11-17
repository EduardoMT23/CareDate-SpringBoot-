package inicio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "inicio.model_SB")
public class Inicio {
    public static void main(String[] args) {
        SpringApplication.run(Inicio.class, args);
    }
}
