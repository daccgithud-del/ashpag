package com.diego.ashpag.model;

import java.time.LocalDate; //* importa todas las anotaciones de JPA */
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name="tareas")

public class Tarea {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 100)
    private String titulo;

    // TODO 1: descripcion   -> String, máximo 500 caracteres, puede quedar vacía (null)

    @Column (length=500)
    private String descripcion;

    // TODO 2: categoria     -> String, máximo 50 caracteres, puede quedar vacía

    @Column (length=50)
    private String categoria;

    // TODO 3: prioridad     -> Prioridad, obligatoria, guardada como TEXTO, valor inicial MEDIA

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private Prioridad prioridad = Prioridad.MEDIA;

    // TODO 4: fechaLimite   -> LocalDate, puede quedar vacía

    private LocalDate fechaLimite;

    // TODO 5: completada    -> boolean, obligatorio, valor inicial false

    @Column(nullable=false)
    private boolean completada=false;

    // TODO 6: fechaCreacion -> LocalDateTime, obligatoria y que nunca cambie después de crearse

    @Column(nullable=false, updatable=false)
    private LocalDateTime fechaCreacion;

    // TODO 7: un método con @PrePersist que haga fechaCreacion = LocalDateTime.now()

    @PrePersist
    void alCrear(){
        fechaCreacion=LocalDateTime.now();
    }


    // public Tarea(){

        
        
    // }
    
    public Long getId(){
        return id;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo=titulo;
    }

    public String getDescripcion(){
        return descripcion;
    }

    public void setDescripcion(String descripcion){
        this.descripcion=descripcion;
    }

    public String getCategoria(){
        return categoria;
    }

    public void setCategoria(String categoria){
        this.categoria=categoria;
    }

    public Prioridad getPrioridad(){
        return prioridad;
    }

    public void setPrioridad(Prioridad prioridad){
        this.prioridad=prioridad;
    }

    public LocalDate getFechaLimite(){
        return fechaLimite;
    }

    public void setFechaLimite(LocalDate fechaLimite){
        this.fechaLimite=fechaLimite;

    }

    public boolean isCompletada(){
        return completada;
    }

    public void setCompletada(boolean completada){
        this.completada=completada;
    }

    public LocalDateTime getFechaCreacion(){
        return fechaCreacion;
    }





}
