package com.diego.ashpag.repository;

import com.diego.ashpag.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {

    List<Tarea> findByCompletadaFalse();
    
}
