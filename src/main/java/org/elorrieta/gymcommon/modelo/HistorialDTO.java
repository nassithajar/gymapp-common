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


/**
 * Data transfer object representing a workout history record.
 *
 * <p>Stores information about workout completion, difficulty level,
 * execution times, progress and associated exercises.</p>
 */
public class HistorialDTO {

    private int ejerciciosCompletados;
    private String estado;
    private String fecha;
    private String id;
    private int nivel;
    private String nombreWorkout;
    private int porcentajeCompletado;
    private int tiempoPrevisto;
    private int tiempoReal;
    private int workoutId;
    private int totalEjercicios;

    /**
     * Creates an empty workout history object.
     */
    public HistorialDTO() {
        // is empty because is serializable object
    }

    /**
     * Returns the number of completed exercises.
     *
     * @return the number of completed exercises
     */
    public int getEjerciciosCompletados() {
        return ejerciciosCompletados;
    }

    /**
     * Sets the number of completed exercises.
     *
     * @param ejerciciosCompletados the number of completed exercises
     */
    public void setEjerciciosCompletados(int ejerciciosCompletados) {
        this.ejerciciosCompletados = ejerciciosCompletados;
    }

    /**
     * Returns the workout completion status.
     *
     * @return the workout status
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Sets the workout completion status.
     *
     * @param estado the workout status
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Returns the date associated with the workout history record.
     *
     * @return the workout date
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Sets the date associated with the workout history record.
     *
     * @param fecha the workout date
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Returns the unique identifier of the history record.
     *
     * @return the history record identifier
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the history record.
     *
     * @param id the history record identifier
     */
    public void setId(String id) {
        this.id = id;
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
     * Returns the name of the workout.
     *
     * @return the workout name
     */
    public String getNombreWorkout() {
        return nombreWorkout;
    }

    /**
     * Sets the name of the workout.
     *
     * @param nombreWorkout the workout name
     */
    public void setNombreWorkout(String nombreWorkout) {
        this.nombreWorkout = nombreWorkout;
    }

    /**
     * Returns the workout completion percentage.
     *
     * @return the completion percentage
     */
    public int getPorcentajeCompletado() {
        return porcentajeCompletado;
    }

    /**
     * Sets the workout completion percentage.
     *
     * @param porcentajeCompletado the completion percentage
     */
    public void setPorcentajeCompletado(int porcentajeCompletado) {
        this.porcentajeCompletado = porcentajeCompletado;
    }

    /**
     * Returns the estimated workout duration.
     *
     * @return the estimated duration
     */
    public int getTiempoPrevisto() {
        return tiempoPrevisto;
    }

    /**
     * Sets the estimated workout duration.
     *
     * @param tiempoPrevisto the estimated duration
     */
    public void setTiempoPrevisto(int tiempoPrevisto) {
        this.tiempoPrevisto = tiempoPrevisto;
    }

    /**
     * Returns the actual workout duration.
     *
     * @return the actual duration
     */
    public int getTiempoReal() {
        return tiempoReal;
    }

    /**
     * Sets the actual workout duration.
     *
     * @param tiempoReal the actual duration
     */
    public void setTiempoReal(int tiempoReal) {
        this.tiempoReal = tiempoReal;
    }

    /**
     * Returns the identifier of the associated workout.
     *
     * @return the workout identifier
     */
    public int getWorkoutId() {
        return workoutId;
    }

    /**
     * Sets the identifier of the associated workout.
     *
     * @param workoutId the workout identifier
     */
    public void setWorkoutId(int workoutId) {
        this.workoutId = workoutId;
    }

    /**
     * Returns the total number of exercises in the workout.
     *
     * @return the total number of exercises
     */
    public int getTotalEjercicios() {
        return totalEjercicios;
    }

    /**
     * Sets the total number of exercises in the workout.
     *
     * @param totalEjercicios the total number of exercises
     */
    public void setTotalEjercicios(int totalEjercicios) {
        this.totalEjercicios = totalEjercicios;
    }

    /**
     * Calculates the workout completion percentage based on the number
     * of completed exercises and the total number of exercises.
     *
     * @return the completion percentage as an integer between 0 and 100;
     *         returns 0 if there are no exercises
     */
    public int calcularPorcentaje() {
        int porcentaje = 0;
        if (totalEjercicios > 0) {
            porcentaje = ejerciciosCompletados * 100 / totalEjercicios;
        }

        return porcentaje;
    }
}
