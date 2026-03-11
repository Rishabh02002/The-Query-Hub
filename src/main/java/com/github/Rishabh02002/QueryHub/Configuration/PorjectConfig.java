package com.github.Rishabh02002.QueryHub.Configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PorjectConfig {

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
