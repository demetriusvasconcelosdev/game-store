package dev.study.domain;

import java.util.UUID;

public record Purchase(UUID game, UUID customer) {}
