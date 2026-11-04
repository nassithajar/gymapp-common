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
 * Represents an exercise within a workout.
 *
 * <p>Contains information about the exercise, including its name,
 * description, image, duration and associated series.</p>
 *
 * @since 4.0.0
 */
public class Ejercicio implements Serializable {

    private static final long serialVersionUID = 1L;
    private int id;
    private String nombre;
    private String descripcion;
    private String imagen;
    private int tiempo;
    private List<Serie> series = new ArrayList<>();

    /**
     * Creates an empty exercise with an initialized series list.
     */
    public Ejercicio() {}

    /**
     * Creates an exercise with the specified identifier, name, description,
     * image and series.
     *
     * @param id the exercise identifier
     * @param nombre the exercise name
     * @param descripcion the exercise description
     * @param imagen the image associated with the exercise
     * @param series the list of series associated with the exercise
     */
    public Ejercicio(int id, String nombre, String descripcion, String imagen, List<Serie> series) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagen = imagen;
        setSeries(series);
    }

    /**
     * Returns the exercise identifier.
     *
     * @return the exercise identifier
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the exercise identifier.
     *
     * @param id the exercise identifier
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Returns the exercise name.
     *
     * @return the exercise name
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Sets the exercise name.
     *
     * @param nombre the exercise name
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Returns the exercise description.
     *
     * @return the exercise description
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Sets the exercise description.
     *
     * @param descripcion the exercise description
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Returns the image associated with the exercise.
     *
     * @return the exercise image
     */
    public String getImagen() {
        return imagen;
    }

    /**
     * Sets the image associated with the exercise.
     *
     * @param imagen the exercise image
     */
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    /**
     * Returns the exercise duration.
     *
     * @return the exercise duration
     */
    public int getTiempo() {
        return tiempo;
    }

    /**
     * Sets the exercise duration.
     *
     * @param tiempo the exercise duration
     */
    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    /**
     * Returns the list of series associated with the exercise.
     *
     * @return the list of series
     */
    public List<Serie> getSeries() {
        return series;
    }

    /**
     * Sets the list of series associated with the exercise.
     * If the specified list is null, an empty list is assigned instead.
     *
     * @param series the list of series to assign
     */
    public void setSeries(List<Serie> series) {
        if (series != null) {
            this.series = series;
        } else {
            this.series = new ArrayList<>();
        }
    }

    /**
     * Adds a series to the exercise.
     *
     * @param serie the series to add
     */
    public void anadirSerie(Serie serie) {
        series.add(serie);
    }

    /**
     * Returns the series at the specified position.
     *
     * @param posicion the zero-based position of the series
     * @return the series at the specified position, or {@code null}
     *         if the position is invalid
     */
    public Serie obtenerSerie(int posicion) {
        Serie serie = null;

        if (posicion >= 0 && posicion < series.size()) {
            serie = series.get(posicion);
        }

        return serie;
    }

    /**
     * Returns the number of series associated with the exercise.
     *
     * @return the number of series
     */
    public int getNumeroSeries() {
        return series.size();
    }

    /**
     * Returns the exercise name as its string representation.
     *
     * @return the exercise name
     */
    @Override
    public String toString() {
        return nombre;
    }
}

