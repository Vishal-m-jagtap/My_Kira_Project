package com.tp.config;

import com.tp.model.dto.OrderDto;
import com.tp.model.entities.Order;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import com.tp.model.dto.UserDto;
import com.tp.model.entities.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;

@Configuration
public class MapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        modelMapper.getConfiguration().setSkipNullEnabled(true);

        // ✅ Skip setting the ID
        TypeMap<UserDto, User> typeMap = modelMapper.createTypeMap(UserDto.class, User.class);
        typeMap.addMappings(mapper -> mapper.skip(User::setId));

        return modelMapper;
    }

    @Bean
    public MultipartResolver multipartResolver() {
        return new StandardServletMultipartResolver();
    }
}
