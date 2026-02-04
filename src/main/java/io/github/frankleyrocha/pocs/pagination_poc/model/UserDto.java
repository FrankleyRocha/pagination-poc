package io.github.frankleyrocha.pocs.pagination_poc.model;

public record UserDto(
                int id,
                String email,
                String first_name,
                String last_name,
                String avatar) {
}
