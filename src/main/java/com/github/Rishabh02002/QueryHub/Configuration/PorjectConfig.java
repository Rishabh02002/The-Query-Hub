package com.github.Rishabh02002.QueryHub.Configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.github.Rishabh02002.QueryHub.Model.QuestionResponseDto;
import com.github.Rishabh02002.QueryHub.entities.Questions;

@Configuration
public class PorjectConfig {

    @Bean
    public ModelMapper modelMapper() {
     ModelMapper modelMapper=new ModelMapper();
        // Explicitly map Question Entity to QuestionResponseDto
        modelMapper.typeMap(Questions.class, QuestionResponseDto.class).addMappings(mapper -> {
            // Map the User's ID (long) to the DTO's authorId (String)
            mapper.map(src -> src.getUser().getId(), QuestionResponseDto::setAuthorId);
            
            // Map the User's Name to authorName
            mapper.map(src -> src.getUser().getName(), QuestionResponseDto::setAuthorName);
            
            // // Map the User's Institute to instituteName
            // mapper.map(src -> src.getUser().getAdmin().getInstituteName(), QuestionResponseDto::setInstituteName);
        });
        return modelMapper;
    }
}
