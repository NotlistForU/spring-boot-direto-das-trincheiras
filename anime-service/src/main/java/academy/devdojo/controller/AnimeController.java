package academy.devdojo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("v1/animes")
public class AnimeController {

    @GetMapping()
    public List<String> getAnimes() {
        return List.of("Psycho-Pass", "Berserk");
    }

}
