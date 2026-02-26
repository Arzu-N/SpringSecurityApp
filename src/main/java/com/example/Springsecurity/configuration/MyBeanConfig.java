package com.example.Springsecurity.configuration;
import ch.qos.logback.classic.layout.TTLLLayout;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Scope;

@Configurable
public class MyBeanConfig {
    @Bean
    @Scope("prototype")
    public TTLLLayout layout(){
        return new TTLLLayout();
    }

}
