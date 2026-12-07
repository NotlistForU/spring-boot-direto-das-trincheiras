package academy.devdojo.controller;

import academy.devdojo.domain.Producer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@RestController
@RequestMapping("v1/producers")
public class ProducerController {

    @GetMapping()
    public List<Producer> getProducer(@RequestParam(required = false) String name) {

        List<Producer> producers = Producer.getProducers();

        if (name == null) {
            return producers;
        }
        return Producer.getProducers().stream()
                .filter(producer -> producer.getName().equalsIgnoreCase(name))
                .toList();

    }

    @GetMapping("{id}")
    public Producer getProducerById(@PathVariable long id) {
        return Producer.getProducers()
                .stream()
                .filter(producer -> producer.getId().equals(id)).findFirst()
                .orElse(null);
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE,
    headers = "x-api-key=1234")
    public ResponseEntity<List<Producer>> save(@RequestBody Producer producer) {
        log.info("Producer received: '{}'", producer.getName());
        producer.setId(ThreadLocalRandom.current().nextLong(3, 100));
        Producer.getProducers().add(producer);
        var responseHeaders = new HttpHeaders();
        responseHeaders.add("Authorization", "My key");
        return ResponseEntity.status(HttpStatus.CREATED).headers(responseHeaders).body(Producer.getProducers());
    }

}
