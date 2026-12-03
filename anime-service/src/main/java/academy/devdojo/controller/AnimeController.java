package academy.devdojo.controller;

import academy.devdojo.domain.Anime;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.random.RandomGenerator;

@Slf4j
@RestController
@RequestMapping("v1/animes")
public class AnimeController {

    @GetMapping()
    public List<Anime> getAnimes(@RequestParam(required = false) String name) {

        List<Anime> animes = Anime.getAnimes();

        if (name == null) {
            return animes;
        }
        return Anime.getAnimes().stream()
                .filter(anime -> anime.getName().equalsIgnoreCase(name))
                .toList();

    }

    @GetMapping("{id}")
    public Anime getAnimeById(@PathVariable long id) {
        return Anime.getAnimes()
                .stream()
                .filter(anime -> anime.getId().equals(id)).findFirst()
                .orElse(null);
    }

    @PostMapping
    public List<Anime> save(@RequestBody Anime anime) {
        log.info("Anime received: '{}'", anime.getName());
        anime.setId(ThreadLocalRandom.current().nextLong(3, 100));
        Anime.getAnimes().add(anime);
        return Anime.getAnimes();
    }

}
