package com.archana.urlshortener.controller;

import com.archana.urlshortener.model.Url;
import com.archana.urlshortener.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import java.util.UUID;

@RestController
public class UrlController {

    @Autowired
    private UrlRepository repo;

    @PostMapping("/shorten")
    public Url shorten(@RequestBody Url url) {
        String code = UUID.randomUUID().toString().substring(0,6);
        url.setShortCode(code);
        return repo.save(url);
    }

    @GetMapping("/{code}")
    public void redirect(@PathVariable String code, HttpServletResponse response) throws IOException {
        Url url = repo.findByShortCode(code);
        if (url == null) {
            response.sendError(404, "URL not found");
            return;
        }

        response.sendRedirect(url.getLongUrl());
    }
}