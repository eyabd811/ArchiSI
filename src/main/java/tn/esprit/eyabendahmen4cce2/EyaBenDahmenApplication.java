package tn.esprit.eyabendahmen4cce2;

import jdk.jfr.Enabled;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;
@EnableAspectJAutoProxy
@EnableScheduling
@SpringBootApplication
public class EyaBenDahmenApplication {

    public static void main(String[] args) {
        SpringApplication.run(EyaBenDahmenApplication.class, args);
    }

}
