package com.diego.ashpag.repository;

import com.diego.ashpag.model.Tarea;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TareaRepositoryTest {

    @Autowired
    private TareaRepository repository;

    @Test
    void soloDevuelveLasPendientes() {
        Tarea pendiente = new Tarea();
        pendiente.setTitulo("Estudiar Redes");
        repository.save(pendiente);

        Tarea hecha = new Tarea();
        hecha.setTitulo("Ir al gym");
        hecha.setCompletada(true);
        repository.save(hecha);

        List<Tarea> resultado = repository.findByCompletadaFalse();

        assertEquals(1, resultado.size());
        assertEquals("Estudiar Redes", resultado.get(0).getTitulo());
    }
}