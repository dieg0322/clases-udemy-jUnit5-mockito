package org.mockito.services;

import org.mockito.models.Examen;

import java.util.Optional;

public interface Service {

    Optional<Examen> findExam(String nombre);
    Examen findExamByName(String nombre);
}
