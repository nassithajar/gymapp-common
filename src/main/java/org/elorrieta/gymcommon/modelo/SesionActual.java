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
 * Represents the current state of a workout session.
 *
 * <p>Stores information about the active workout, current exercise,
 * series progress, remaining time, session status and last update date.</p>
 *
 * @since 4.0.0
 */
public class SesionActual implements Serializable {

    /**
     * Serialization identifier for this class.
     */
    private static final long serialVersionUID = 1L;

    private int workoutId;
    private int ejercicioActual;
    private int serieActual;
    private int segundosRestantes;
    private int tiempoEjercicio;
    private String estado;
    private String fechaActualizacion;
    private int seriesCompletadas;

    /**
     * Returns the number of completed series.
     *
     * @return the number of completed series
     */
    public int getSeriesCompletadas() {
        return seriesCompletadas;
    }

    /**
     * Sets the number of completed series.
     *
     * @param seriesCompletadas the number of completed series
     */
    public void setSeriesCompletadas(int seriesCompletadas) {
        this.seriesCompletadas = seriesCompletadas;
    }

    /**
     * Returns the serialization identifier of this class.
     *
     * @return the serialization identifier
     */
    public static long getSerialversionuid() {
        return serialVersionUID;
    }

    /**
     * Creates an empty current workout session.
     */
    public SesionActual() {}

    /**
     * Returns the identifier of the current workout.
     *
     * @return the workout identifier
     */
    public int getWorkoutId() {
        return workoutId;
    }

    /**
     * Sets the identifier of the current workout.
     *
     * @param workoutId the workout identifier
     */
    public void setWorkoutId(int workoutId) {
        this.workoutId = workoutId;
    }

    /**
     * Returns the index or identifier of the current exercise.
     *
     * @return the current exercise value
     */
    public int getEjercicioActual() {
        return ejercicioActual;
    }

    /**
     * Sets the current exercise value.
     *
     * @param ejercicioActual the current exercise value
     */
    public void setEjercicioActual(int ejercicioActual) {
        this.ejercicioActual = ejercicioActual;
    }

    /**
     * Returns the current series number.
     *
     * @return the current series number
     */
    public int getSerieActual() {
        return serieActual;
    }

    /**
     * Sets the current series number.
     *
     * @param serieActual the current series number
     */
    public void setSerieActual(int serieActual) {
        this.serieActual = serieActual;
    }

    /**
     * Returns the remaining time in seconds.
     *
     * @return the remaining time in seconds
     */
    public int getSegundosRestantes() {
        return segundosRestantes;
    }

    /**
     * Sets the remaining time in seconds.
     *
     * @param segundosRestantes the remaining time in seconds
     */
    public void setSegundosRestantes(int segundosRestantes) {
        this.segundosRestantes = segundosRestantes;
    }

    /**
     * Returns the duration of the current exercise.
     *
     * @return the exercise duration
     */
    public int getTiempoEjercicio() {
        return tiempoEjercicio;
    }

    /**
     * Sets the duration of the current exercise.
     *
     * @param tiempoEjercicio the exercise duration
     */
    public void setTiempoEjercicio(int tiempoEjercicio) {
        this.tiempoEjercicio = tiempoEjercicio;
    }

    /**
     * Returns the current session status.
     *
     * @return the session status
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Sets the current session status.
     *
     * @param estado the session status
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Returns the date and time of the last session update.
     *
     * @return the last update date and time
     */
    public String getFechaActualizacion() {
        return fechaActualizacion;
    }

    /**
     * Sets the date and time of the last session update.
     *
     * @param fechaActualizacion the last update date and time
     */
    public void setFechaActualizacion(String fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}
