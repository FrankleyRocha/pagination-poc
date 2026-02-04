package io.github.frankleyrocha.pocs.pagination_poc.model;

public record PageResponse<T>(
                int page,
                int per_page,
                int total,
                int total_pages,
                java.util.List<T> data) {
}
