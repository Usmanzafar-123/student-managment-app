package com.example.demo.controller;

import com.example.demo.models.Human;
import com.example.demo.service.HumanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Humans")
public class HumanController {

    private final HumanService service;

    public HumanController(HumanService service) {
        this.service = service;
    }

    @GetMapping
    public List<Human> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Human create(@RequestBody Human h) {
        return service.create(h);
    }

    @GetMapping("/{id}")
    public Human getOne(@PathVariable Long id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id);
    }
}


