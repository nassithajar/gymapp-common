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


/**
 * Represents a set within an exercise, including its number, name,
 * repetitions, duration, rest time and associated image.
 *
 * @since 4.0.0
 */
public class Serie implements Serializable {

    /**
     * Serialization identifier for this class.
     */
    private static final long serialVersionUID = 1L;

    private int numero;
    private String nombre;
    private int repeticiones;
    private int duracionSegundos;
    private int descansoSegundos;
    private String imagen;

    /**
     * Creates an empty series.
     */
    public Serie() {
        super();
    }

    /**
     * Creates a series with the specified number, name, repetitions,
     * duration, rest time and image.
     *
     * @param numero the series number
     * @param nombre the series name
     * @param repeticiones the number of repetitions
     * @param duracionSegundos the duration of the series in seconds
     * @param descansoSegundos the rest time after the series in seconds
     * @param imagen the image associated with the series
     */
    public Serie(
            int numero, String nombre, int repeticiones, int duracionSegundos, int descansoSegundos, String imagen) {
        super();
        this.numero = numero;
        this.nombre = nombre;
        this.repeticiones = repeticiones;
        this.duracionSegundos = duracionSegundos;
        this.descansoSegundos = descansoSegundos;
        this.imagen = imagen;
    }

    /**
     * Returns the series number.
     *
     * @return the series number
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Sets the series number.
     *
     * @param numero the series number
     */
    public void setNumero(int numero) {
        this.numero = numero;
    }

    /**
     * Returns the series name.
     *
     * @return the series name
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Sets the series name.
     *
     * @param nombre the series name
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Returns the number of repetitions.
     *
     * @return the number of repetitions
     */
    public int getRepeticiones() {
        return repeticiones;
    }

    /**
     * Sets the number of repetitions.
     *
     * @param repeticiones the number of repetitions
     */
    public void setRepeticiones(int repeticiones) {
        this.repeticiones = repeticiones;
    }

    /**
     * Returns the series duration in seconds.
     *
     * @return the duration in seconds
     */
    public int getDuracionSegundos() {
        return duracionSegundos;
    }

    /**
     * Sets the series duration in seconds.
     *
     * @param duracionSegundos the duration in seconds
     */
    public void setDuracionSegundos(int duracionSegundos) {
        this.duracionSegundos = duracionSegundos;
    }

    /**
     * Returns the rest time after the series in seconds.
     *
     * @return the rest time in seconds
     */
    public int getDescansoSegundos() {
        return descansoSegundos;
    }

    /**
     * Sets the rest time after the series in seconds.
     *
     * @param descansoSegundos the rest time in seconds
     */
    public void setDescansoSegundos(int descansoSegundos) {
        this.descansoSegundos = descansoSegundos;
    }

    /**
     * Returns the image associated with the series.
     *
     * @return the series image
     */
    public String getImagen() {
        return imagen;
    }

    /**
     * Sets the image associated with the series.
     *
     * @param imagen the series image
     */
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    /**
     * Returns the serialization identifier of this class.
     *
     * @return the serialization identifier
     */
    public static long getSerialversionuid() {
        return serialVersionUID;
    }
}
