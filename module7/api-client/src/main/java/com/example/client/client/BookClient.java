package com.example.client.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "book-service")
public interface BookClient {

    @GetMapping("/api/books")
    List<Object> getAllBooks();

    @GetMapping("/api/books/{id}")
    Object getBookById(@PathVariable("id") Long id);
}
