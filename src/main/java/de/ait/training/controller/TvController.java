package de.ait.training.controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@RequestMapping("/api/tv")
public class TvController {

    @GetMapping("/channels")
    public List<String> getChannels() {
        return List.of("HBO", "Netflix TV", "Discovery", "National Geographic");
    }

    @GetMapping("movie")
    public List<String> getMovies() {
        return List.of("Interstellar", "Matrix", "Inception");
    }
}
