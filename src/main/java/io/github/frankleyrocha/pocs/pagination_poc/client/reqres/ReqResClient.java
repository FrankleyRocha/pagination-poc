package io.github.frankleyrocha.pocs.pagination_poc.client.reqres;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;

import io.github.frankleyrocha.pocs.pagination_poc.model.PageResponse;
import io.github.frankleyrocha.pocs.pagination_poc.model.UserDto;

public interface ReqResClient {

    @GetExchange("/users")
    PageResponse<UserDto> listUsers(
            @RequestParam() int page,
            @RequestParam("per_page") int perPage);

}
