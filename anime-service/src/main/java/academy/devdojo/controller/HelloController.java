package academy.devdojo.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("v1/greetings")
public class HelloController {

    @GetMapping
    public String hi() {
        return "OMAE WA MO SHINDE IRU";
    }

    @PostMapping
    public String save(@RequestBody String name) {
        log.info("save: '{}'", name);
        return name;
    }
}
