package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("api/v1")

public class HelloController {

    @GetMapping("/hello")
    public  String hello() {
        return "hello, this is my first project";
    }


    @GetMapping
    public  String hello1() {
        return "hello";
    }
}
