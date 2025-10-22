package org.mockito.services;

import org.mockito.models.Examen;
import org.mockito.repository.PreguntasRepository;
import org.mockito.repository.Repository;

import java.util.List;
import java.util.Optional;

public class ServiceImpl implements Service {

    private Repository repository;

    private PreguntasRepository preguntasRepository;

    public ServiceImpl(Repository repository, PreguntasRepository preguntasRepository) {
        this.repository = repository;
        this.preguntasRepository = preguntasRepository;
    }

    @Override
    public Optional<Examen> findExam(String nombre) {
        return repository.findExam()
                .stream().filter(e -> e.getNombre().contains(nombre)).findFirst();

    }

    @Override
    public Examen findExamByName(String nombre) {
        Optional<Examen> curso = findExam(nombre);
        Examen examen = null;

        if(curso.isPresent()){
            examen = curso.orElseThrow();
            List<String> preguntas = preguntasRepository.findPreguntas(examen.getId());
            examen.setPreguntas(preguntas);

        }


        return examen;
    }
}
