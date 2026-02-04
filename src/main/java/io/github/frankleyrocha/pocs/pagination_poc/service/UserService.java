package io.github.frankleyrocha.pocs.pagination_poc.service;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import io.github.frankleyrocha.pocs.pagination_poc.client.reqres.ReqResClient;
import io.github.frankleyrocha.pocs.pagination_poc.model.UserDto;
import io.github.frankleyrocha.pocs.pagination_poc.util.PageFetchers;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
public class UserService {

    private final ReqResClient client;

    public UserService(ReqResClient client) {
        this.client = client;
    }

    @Retry(name = "reqresClient")
    @CircuitBreaker(name = "reqresClient")
    @Cacheable(cacheNames = "reqres-users")
    public List<UserDto> fetchAllUsers() {
        return PageFetchers.fetchAllByTotalPages(
                page -> client.listUsers(page, 3));
    }
}
