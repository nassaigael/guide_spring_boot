package school.hei.guide_spring_boot.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import school.hei.guide_spring_boot.Models.GreetingModel;

@RestController
public class Greeting {

    @GetMapping("/greeting")
    public ResponseEntity<GreetingModel> greetingWithName(
            @RequestParam (defaultValue = "World")String name
    ) {
        return ResponseEntity.ok(new GreetingModel(1, "Hello, " + name + "!"));
    }
}
