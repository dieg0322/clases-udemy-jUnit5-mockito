package org.mockito.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.models.Examen;
import org.mockito.repository.PreguntasRepository;
import org.mockito.repository.Repository;
import org.mockito.repository.TimerRepository;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class ServiceImplTest {

    Repository repository;

    PreguntasRepository preguntasRepository;
    Service service;

    @BeforeEach
    void setUp() {
        repository = mock(TimerRepository.class);
        preguntasRepository = mock(PreguntasRepository.class);
        service = new ServiceImpl(repository, preguntasRepository);
    }

    @Test
    void findExam() {
        List<Examen> cursos = Arrays.asList(new Examen(5L,"Matematicas"),
                new Examen(6L, "Comunicación"));
        when(repository.findExam()).thenReturn(cursos);

        Optional<Examen> curso = service.findExam("Matematicas");

        assertTrue(curso.isPresent());

    }

    @Test
    void findExamEmptyList() {
        List<Examen> cursos = Collections.emptyList();
        when(repository.findExam()).thenReturn(cursos);

        Optional<Examen> curso = service.findExam("RM");

        assertFalse(curso.isPresent());

    }
}