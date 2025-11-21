package com.vamsi.Project1;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class greet {
    @RequestMapping("/")
    public String greets(){
        return "Hello Vamsi, Your new project is started, ohoo";
    }
}
