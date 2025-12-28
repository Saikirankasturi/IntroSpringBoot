package com.springboot.sai.week1.IntroToSpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DbService {


   @Autowired   // Field Dependency Injection
   private DB db;

   ///final private DB db;  // Constructor Dependency Injection

    // Constructor Dependency Injection
//    public DbService(DB db){
//        this.db=db;
//
//    }

    String getData() {
        return db.getData();
    }



}
