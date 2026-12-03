package com.customer.text.Controller;

import lombok.ToString;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @GetMapping("nihao")
    public String nihao(){
        return "nihao";
    }

    @PostMapping("gedao")
    public String gedao(@RequestParam("messag") String message){
            return message;
    }

    @PostMapping("gao")
    @ResponseBody
    public String gao( String message){
        return message;
    }

    @PostMapping("bianliang/{id}")
    public String bianlian(@PathVariable("id") Integer d){
        return "this" + d;



    }
}
