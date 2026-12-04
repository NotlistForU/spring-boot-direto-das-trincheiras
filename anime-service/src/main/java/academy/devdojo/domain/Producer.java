package academy.devdojo.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Producer {

    private Long id;
    private String name;

    @Getter
    private static List<Producer> producers = new ArrayList<>();

    static {
        var bandaiNanco = new Producer(1L, "Bandai Nanco");
        var egoist = new Producer(2L, "Egoist");
        var Miura = new Producer(3L, "Miura");

        producers.addAll(List.of(bandaiNanco, egoist, Miura));
    }

    public Producer(String name) {
        this.name = name;
    }

}
