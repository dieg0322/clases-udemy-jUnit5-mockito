package org.mockito.repository;

import org.mockito.models.Examen;
import java.util.List;

public interface Repository {

    List<Examen> findExam();

}
