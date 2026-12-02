package com.example.demo.ui;

import com.example.demo.data.AlgoRepository;
import com.example.demo.domain.modelo.Algo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/algos")
public class RestAlgos {


private final AlgoRepository algoRepository;

    public RestAlgos(AlgoRepository algoRepository) {
        this.algoRepository = algoRepository;
    }

    @GetMapping
    public List<Algo> listAlgos(HttpSession session){
        return algoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Algo getAlgo(@PathVariable int id) {
        return algoRepository.findById(id).get();
    }


    @PostMapping
    public Algo newAlgo(@RequestBody Algo algo) {
        return algoRepository.save(algo);
    }
}
