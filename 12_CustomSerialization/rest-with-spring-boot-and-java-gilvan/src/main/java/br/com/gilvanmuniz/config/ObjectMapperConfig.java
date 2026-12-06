package br.com.gilvanmuniz.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ObjectMapperConfig {

    @Bean
    public ObjectMapper objectMapper(){
        ObjectMapper mapper = new ObjectMapper(); //esse cara faze reriderização no JSON

        SimpleFilterProvider filters = new SimpleFilterProvider()
                .addFilter("PersonFilter",            // sensitiveData é o nome do campo
                        SimpleBeanPropertyFilter.serializeAllExcept("sensitiveData"));
                                                // "sensitiveData", "lastName" é o nome dos campos
        //ai não reinderiza este campo
         // exemplo  SimpleBeanPropertyFilter.serializeAllExcept("sensitiveData", "lastName"));

        mapper.setFilterProvider(filters);
        return mapper;
    }
}
