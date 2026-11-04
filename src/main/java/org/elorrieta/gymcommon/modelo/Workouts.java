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
 * Represents a collection of workouts.
 *
 * <p>Provides operations to manage workouts and filter them by difficulty
 * level.</p>
 *
 * @author
 * @since 4.0.0
 */
public class Workouts implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<Workout> workouts;

    /**
     * Creates an empty collection of workouts.
     */
    public Workouts() {
        this.workouts = new ArrayList<>();
    }

    /**
     * Creates a collection initialized with the specified workouts.
     *
     * @param workouts the list of workouts to initialize the collection with
     */
    public Workouts(List<Workout> workouts) {
        this.workouts = workouts;
    }

    /**
     * Returns the list of workouts.
     *
     * @return the list of workouts
     */
    public List<Workout> getWorkouts() {
        return workouts;
    }

    /**
     * Replaces the current list of workouts.
     *
     * @param workouts the new list of workouts
     */
    public void setWorkouts(List<Workout> workouts) {
        this.workouts = workouts;
    }

    /**
     * Adds a workout to the collection.
     *
     * @param workout the workout to add
     */
    public void addWorkout(Workout workout) {
        this.workouts.add(workout);
    }

    /**
     * Returns a new collection containing only workouts whose difficulty
     * level exactly matches the specified level.
     *
     * @param nivel the exact difficulty level to filter by
     * @return a new {@link Workouts} instance containing the matching workouts;
     *         an empty collection if no workouts match
     */
    public Workouts filtrarPorNivelEspecifico(int nivel) {
        List<Workout> resultado = new ArrayList<>();

        for (Workout w : workouts) {
            if (w.getNivel() == nivel) {
                resultado.add(w);
            }
        }

        return new Workouts(resultado);
    }

    /**
     * Returns a new collection containing workouts whose difficulty level
     * is less than or equal to the specified level.
     *
     * @param nivel the maximum difficulty level allowed
     * @return a new {@link Workouts} instance containing the matching workouts;
     *         an empty collection if no workouts match
     */
    public Workouts filtrarHastaNivel(int nivel) {
        List<Workout> resultado = new ArrayList<>();

        for (Workout w : workouts) {
            if (w.getNivel() <= nivel) {
                resultado.add(w);
            }
        }

        return new Workouts(resultado);
    }
}
