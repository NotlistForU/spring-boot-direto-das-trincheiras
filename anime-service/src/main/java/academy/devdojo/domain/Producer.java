package academy.devdojo.domain;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
public class Producer {

    private Long id;
    private String name;
    private LocalDateTime createdAt;

    @Getter
    private static List<Producer> producers = new ArrayList<>();

    static {
        var bandaiNanco = Producer.builder().id(1L).name("Bandai Nanco").createdAt(LocalDateTime.now()).build();
        var egoist = Producer.builder().id(2L).name("Egoist").createdAt(LocalDateTime.now()).build();
        var Miura = Producer.builder().id(3L).name("Miura").createdAt(LocalDateTime.now()).build();

        producers.addAll(List.of(bandaiNanco, egoist, Miura));
    }
}
