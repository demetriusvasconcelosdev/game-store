package dev.study;

import java.util.*;
import dev.study.domain.Game;
import dev.study.domain.Purchase;
import dev.study.application.CatalogService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

@RestController
public class Catalog {
    private final CatalogService service;
    public Catalog(CatalogService service) { this.service = service; }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(BAD_REQUEST)
    void invalid() {}

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(NOT_FOUND)
    void missing() {}

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(CONFLICT)
    void conflict() {}

    @PostMapping("/games")
    UUID add(@RequestBody Game game) {
        return service.add(game);
    }

    @PostMapping("/customers")
    UUID register(@RequestParam String name) {
        return service.register(name);
    }

    @PostMapping("/purchases")
    UUID buy(@RequestBody Purchase sale) {
        return service.buy(sale);
    }

    @GetMapping("/store")
    Object store() {
        return service.store();
    }
}
