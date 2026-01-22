package com.edu.obwiki_end;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.edu.obwiki_end.mapper")
public class ObwikiEndApplication {

    public static void main(String[] args) {
        SpringApplication.run(ObwikiEndApplication.class, args);
    }

}
