package com.springboot.sai.week1.IntroToSpringBoot;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean   // one bean
    @Scope("prototype")  // diff obj created i.e second bean
    //  @Scope("singleton")
    Apple getApple(){
        return new Apple();
    }
}
