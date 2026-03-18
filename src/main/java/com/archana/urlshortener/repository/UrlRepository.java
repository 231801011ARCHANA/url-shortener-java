package com.archana.urlshortener.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.archana.urlshortener.model.Url;

public interface UrlRepository extends JpaRepository<Url, Integer> {
    Url findByShortCode(String shortCode);
}