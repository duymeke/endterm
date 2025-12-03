package com.duymeke.endterm.api;


import com.duymeke.endterm.models.UserModel;
import com.duymeke.endterm.services.impl.MyUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class UserApi {

    private final MyUserService userService;

    @GetMapping
    public String test() {
        return "test";
    }

    @PostMapping("/register")
    public void register(@RequestBody UserModel model) {
        userService.register(model);
    }


}
