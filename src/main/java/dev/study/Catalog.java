package dev.study;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

@RestController
public class Catalog {
    record Game(String title, int cents) {}
    record Purchase(UUID game, UUID customer) {}
    final Map<UUID,Game> games = new ConcurrentHashMap<>();
    final Map<UUID,String> customers = new ConcurrentHashMap<>();
    final Map<UUID,Purchase> purchases = new ConcurrentHashMap<>();

    @PostMapping("/games")
    UUID add(@RequestBody Game game) {
        if (game.cents()<0 || game.title()==null || game.title().isBlank()) throw new ResponseStatusException(BAD_REQUEST);
        UUID id=UUID.randomUUID();
        games.put(id,game);
        return id;
    }

    @PostMapping("/customers")
    UUID register(@RequestParam String name) {
        if (name.isBlank()) throw new ResponseStatusException(BAD_REQUEST);
        UUID id=UUID.randomUUID();
        customers.put(id,name);
        return id;
    }

    @PostMapping("/purchases")
    UUID buy(@RequestBody Purchase sale) {
        if (!games.containsKey(sale.game()) || !customers.containsKey(sale.customer())) throw new ResponseStatusException(NOT_FOUND);
        UUID id=UUID.randomUUID();
        purchases.put(id,sale);
        return id;
    }

    @GetMapping("/store")
    Object store() {
        return Map.of("games",games,"customers",customers,"purchases",purchases);
    }
}
