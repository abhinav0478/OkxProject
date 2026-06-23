package controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dao.UserRepository;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;
import request.LoginRequest;
import response.LoginResponse;
import service.UserService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    
    public AuthController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {

        boolean valid =
                userService.login(
                        request.getUsername(),
                        request.getPassword()
                );

        if (!valid) {

            return ResponseEntity.badRequest()
                    .body(
                            new LoginResponse(
                                    "Invalid Credentials"
                            )
                    );
        }

        return ResponseEntity.ok(
                new LoginResponse(
                        "Login Successful"
                )
        );
    }
}