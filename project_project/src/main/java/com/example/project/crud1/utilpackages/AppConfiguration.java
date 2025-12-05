package com.example.project.crud1.utilpackages;



import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class AppConfiguration {
@Bean
public ModelMapper mapper() {
ModelMapper mm = new ModelMapper();

return mm;
}
}