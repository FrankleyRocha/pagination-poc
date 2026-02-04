package io.github.frankleyrocha.pocs.pagination_poc.rest;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.frankleyrocha.pocs.pagination_poc.model.UserDto;
import io.github.frankleyrocha.pocs.pagination_poc.service.UserService;

@RestController
@RequestMapping("/v1")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<UserDto> listUsers() {
        return userService.fetchAllUsers();
    }

}
