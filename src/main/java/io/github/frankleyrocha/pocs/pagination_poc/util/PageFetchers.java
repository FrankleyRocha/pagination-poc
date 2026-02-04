package io.github.frankleyrocha.pocs.pagination_poc.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import io.github.frankleyrocha.pocs.pagination_poc.model.PageResponse;

public final class PageFetchers {

    private PageFetchers() {
    }

    public static <T> List<T> fetchAllByTotalPages(IntFunction<PageResponse<T>> fetchPage) {
        List<T> all = new ArrayList<>();

        int page = 1;
        PageResponse<T> first = fetchPage.apply(page);

        all.addAll(first.data());

        int totalPages = first.total_pages();
        for (page = 2; page <= totalPages; page++) {
            PageResponse<T> resp = fetchPage.apply(page);
            all.addAll(resp.data());
        }

        return all;
    }
}
