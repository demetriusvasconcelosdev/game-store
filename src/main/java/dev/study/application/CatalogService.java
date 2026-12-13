package dev.study.application;

import dev.study.domain.Game;
import dev.study.domain.Purchase;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class CatalogService {
    final Map<UUID,Game> games = new ConcurrentHashMap<>();
    final Map<UUID,String> customers = new ConcurrentHashMap<>();
    final Map<UUID,Purchase> purchases = new ConcurrentHashMap<>();

    public UUID add(Game game) {
        if (game.cents()<0 || game.title()==null || game.title().isBlank()) throw new IllegalArgumentException();
        UUID id=UUID.randomUUID();
        games.put(id,game);
        return id;
    }

    public UUID register(String name) {
        if (name.isBlank()) throw new IllegalArgumentException();
        UUID id=UUID.randomUUID();
        customers.put(id,name);
        return id;
    }

    public UUID buy(Purchase sale) {
        if (!games.containsKey(sale.game()) || !customers.containsKey(sale.customer())) throw new NoSuchElementException();
        UUID id=UUID.randomUUID();
        purchases.put(id,sale);
        return id;
    }

    public Object store() {
        return Map.of("games",games,"customers",customers,"purchases",purchases);
    }
}
