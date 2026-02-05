package net.engineeringdigest.journalApp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Rest Controller anno helps in making java class Apis
@RestController
public class MyClass  {

    @GetMapping("say/hello")
    public String sayHello(){
        return "hello";
    }
}
