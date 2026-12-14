package spring.com;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages="spring.com")
@PropertySource("classpath:application.properties")
public class Configurations {

}
