package academy.devdojo.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Anime {

    private Long id;
    private String name;

    @Getter
    private static List<Anime> animes = new ArrayList<>();

    static {
        var codeGears = new Anime(1L, "CodeGears");
        var psychoPass = new Anime(2L, "Psycho-Pass");
        var berserker = new Anime(3L, "Berserker");

        animes.addAll(List.of(codeGears, psychoPass, berserker));
    }

    public Anime(String name) {
        this.name = name;
    }

}
