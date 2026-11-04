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
 * Represents a user with personal information, authentication credentials,
 * date of birth and difficulty level.
 *
 * @since 4.0.0
 */
public class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;
    private String nombre;
    private String apellidos;
    private String email;
    private String contrasena;
    private String fechaNacimiento;
    private int nivel;

    /**
     * Creates an empty user.
     */
    public Usuario() {}

    /**
     * Creates a user with the specified personal information and difficulty level.
     *
     * @param nombre the user's first name
     * @param apellidos the user's last name
     * @param email the user's email address
     * @param contrasena the user's password
     * @param fechaNacimiento the user's date of birth
     * @param nivel the user's difficulty level
     */
    public Usuario(
            String nombre, String apellidos, String email, String contrasena, String fechaNacimiento, int nivel) {
        super();
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.contrasena = contrasena;
        this.fechaNacimiento = fechaNacimiento;
        this.nivel = nivel;
    }

    /**
     * Returns the user's first name.
     *
     * @return the user's first name
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Sets the user's first name.
     *
     * @param nombre the user's first name
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Returns the user's last name.
     *
     * @return the user's last name
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * Sets the user's last name.
     *
     * @param apellidos the user's last name
     */
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    /**
     * Returns the user's email address.
     *
     * @return the user's email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the user's email address.
     *
     * @param email the user's email address
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns the user's password.
     *
     * @return the user's password
     */
    public String getContrasena() {
        return contrasena;
    }

    /**
     * Sets the user's password.
     *
     * @param contrasena the user's password
     */
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    /**
     * Returns the user's date of birth.
     *
     * @return the user's date of birth
     */
    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    /**
     * Sets the user's date of birth.
     *
     * @param fechaNacimiento the user's date of birth
     */
    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    /**
     * Returns the user's difficulty level.
     *
     * @return the user's difficulty level
     */
    public int getNivel() {
        return nivel;
    }

    /**
     * Sets the user's difficulty level.
     *
     * @param nivel the user's difficulty level
     */
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
}
