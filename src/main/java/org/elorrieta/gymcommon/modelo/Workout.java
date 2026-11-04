/*
 * Copyright 2026 DAM Development Team
 *
 * Project: GymApp
 * Authors:
 * - Hajar Nassit
 * - Hanae El Hasnaoui
 * - Mohammed Aouragh 
 * - Brayan
 */
package org.elorrieta.gymcommon.modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


/**
 * Represents a workout containing information about its difficulty,
 * description, multimedia resources and associated exercises.
 *
 * <p>A workout can contain multiple exercises and provides access
 * to its basic information and multimedia resources.</p>
 *
 * @since 4.0.0
 */
public class Workout implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String nombre;
    private String descripcion;
    private int nivel;
    private String imagen;
    private String videoUrl; // URL del video informativo
    private List<Ejercicio> ejercicios;

    /**
     * Creates an empty workout with an initialized exercise list.
     */
    public Workout() {
        this.ejercicios = new ArrayList<>();
    }

    /**
     * Creates a workout with the specified identifier, name,
     * difficulty level and informational video URL.
     *
     * @param id the unique identifier of the workout
     * @param nombre the name of the workout
     * @param nivel the difficulty level of the workout
     * @param videoUrl the URL of the informational video
     */
    public Workout(String id, String nombre, int nivel, String videoUrl) {
        this.id = id;
        this.nombre = nombre;
        this.nivel = nivel;
        this.videoUrl = videoUrl;
        this.ejercicios = new ArrayList<>();
    }

    /**
     * Returns the number of exercises associated with this workout.
     *
     * @return the number of exercises, or {@code 0} if the exercise list is null
     */
    public int getNumeroEjercicios() {
        return ejercicios != null ? ejercicios.size() : 0;
    }

    /**
     * Returns the unique identifier of the workout.
     *
     * @return the workout identifier
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the workout.
     *
     * @param id the workout identifier
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns the name of the workout.
     *
     * @return the workout name
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Sets the name of the workout.
     *
     * @param nombre the workout name
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Returns the difficulty level of the workout.
     *
     * @return the workout difficulty level
     */
    public int getNivel() {
        return nivel;
    }

    /**
     * Sets the difficulty level of the workout.
     *
     * @param nivel the workout difficulty level
     */
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    /**
     * Returns the URL of the informational video.
     *
     * @return the video URL
     */
    public String getVideoUrl() {
        return videoUrl;
    }

    /**
     * Sets the URL of the informational video.
     *
     * @param videoUrl the video URL
     */
    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    /**
     * Returns the list of exercises associated with this workout.
     *
     * @return the list of exercises
     */
    public List<Ejercicio> getEjercicios() {
        return ejercicios;
    }

    /**
     * Sets the list of exercises associated with this workout.
     *
     * @param ejercicios the list of exercises
     */
    public void setEjercicios(List<Ejercicio> ejercicios) {
        this.ejercicios = ejercicios;
    }

    /**
     * Returns the description of the workout.
     *
     * @return the workout description
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Sets the description of the workout.
     *
     * @param descripcion the workout description
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Returns the image associated with the workout.
     *
     * @return the workout image
     */
    public String getImagen() {
        return imagen;
    }

    /**
     * Sets the image associated with the workout.
     *
     * @param imagen the workout image
     */
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}
