package com.ty.pollingapp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RootRedirectController {

    /**
     * Maps the root path ("/") to automatically redirect the user to the login page.
     */
    @GetMapping("/")
    public String redirectToLogin() {
        return "redirect:/login";
    }
}