package org.mockito.repository;

import java.util.List;

public interface PreguntasRepository {

    List<String> findPreguntas(Long id);
}
