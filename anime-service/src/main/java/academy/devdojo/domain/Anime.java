package academy.devdojo.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Anime {

    private Long id;
    private String name;

    public Anime(Long id, String name) {
        this.id = id;
        this.name = name;
    }
    public Anime(String name) {
        this.name = name;
    }

    private static final List<Anime> ANIMES = List.of(
            new Anime(1L, "CodeGears"),
            new Anime(2L, "Psycho-Pass"),
            new Anime(3L, "Berserker")
    );

    public static List<Anime> getAnimes() {
        return ANIMES;
    }
}
