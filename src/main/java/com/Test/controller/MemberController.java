package com.Test.controller;

import com.Test.dto.Product;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("member/signUp")
public class MemberController {

    @GetMapping
    public String signUp(@ModelAttribute Product product) {

        return "member/signUp";
    }

    @PostMapping
    public String addProduct(@Valid Product product, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "member/signUp";
        }
        return "redirect:/";
    }
}
