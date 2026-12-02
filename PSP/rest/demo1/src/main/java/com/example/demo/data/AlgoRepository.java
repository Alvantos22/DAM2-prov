package com.example.demo.data;

import com.example.demo.domain.modelo.Algo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository

public class AlgoRepository {
    private final List<Algo> algos;
    private int nextId = 4;


    public AlgoRepository() {
        this.algos = List.of(
                new Algo(1, 1, "Paralelepipedo", "Un paralelepipedo es un poliedro de seis caras que son paralelogramos."),
                new Algo(2, 1, "Madagascar", "Madagascar es una isla país ubicada en el océano Índico frente a la costa sureste de África."),
                new Algo(3, 2, "Nenufar", "El nenúfar es una planta acuática que pertenece a la familia Nymphaeaceae."),
                new Algo(4, 2, "Clerigo", "Clérigo es un término que se refiere a un miembro del clero o a un sacerdote.")
        );
    }

    public List<Algo> findAll() {
        return new ArrayList<>(algos);
    }



    public Optional<Algo> findById(int id) {
        return algos.stream()
                .filter(algo -> algo.id() == id)
                .findFirst();
    }

    public Algo save (Algo algo) {
        int id = nextId++;
        Algo newAlgo = new Algo(id, algo.userId(), algo.nombre(), algo.descripcion());
        algos.add(newAlgo);
        return newAlgo;
    }

    public Optional<Algo> update(int id, Algo algo) {
        Optional<Algo> existingAlgo = findById(id);
        existingAlgo.ifPresent(a -> {
            algos.remove(a);
            algos.add(new Algo(id, algo.userId(), algo.nombre(), algo.descripcion()));
        });
        return existingAlgo;
    }




}
