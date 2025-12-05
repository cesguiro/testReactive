package es.cesguiro.testReactive.domain.model;

public record User(
        Long id,
        String name,
        String email,
        String password
) {
}
