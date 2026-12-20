package com.diego.ashpag.model;

import jakarta.persistence.*; //* importa todas las anotaciones de JPA */
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="tareas")

public class Tarea {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 100)
    private String titulo;


    public Tarea(){
        
    }
}
