package academy.devdojo.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/heroes")
public class HeroController {
    private static final List<String> HEROES = List.of("Guts", "Zoro", "Kakashi", "Goku");

    @GetMapping()
    public List<String> listAllHeros() {
        return HEROES;
    }

    @GetMapping("filter")
    public List<String> listAllHerosParam(@RequestParam(defaultValue = "") String name) {
        return HEROES.stream().filter(hero -> hero.equalsIgnoreCase(name)).toList();
    }

    @GetMapping("filterList")
    public List<String> listAllHerosParamList(@RequestParam(defaultValue = "") List<String> names) {
        return HEROES.stream().filter(names::contains).toList();
    }

    @GetMapping("{name}/animes/{id}")
    public String getByName(@PathVariable String name, @PathVariable int id) {
        return HEROES.stream().filter(hero -> hero.equalsIgnoreCase(name)).findFirst().orElse("");
    }
}
