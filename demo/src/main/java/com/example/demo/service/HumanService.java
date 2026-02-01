package com.example.demo.service;

import com.example.demo.models.Human;
import com.example.demo.models.Student;
import com.example.demo.repository.HumanRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HumanService {
    private HumanRepository repo;
    public HumanService(HumanRepository repo) {
        this.repo = repo;
    }

    public List<Human> getAll() {
        return repo.findAll();
    }

    public Human create(Human h) {
        return repo.save(h);
    }

    public Human getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public String delete(Long id) {
        repo.deleteById(id);
        return "Deleted";
    }
}
