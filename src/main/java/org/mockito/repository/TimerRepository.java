package org.mockito.repository;

import org.mockito.models.Examen;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class TimerRepository implements Repository{
    @Override
    public List<Examen> findExam() {

        try{
            TimeUnit.SECONDS.sleep(3);

        }catch (InterruptedException e){
            e.printStackTrace();
        }
        return null;
    }
}
