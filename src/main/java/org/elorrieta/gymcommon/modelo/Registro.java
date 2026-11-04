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
 * Represents the data sent to the server to register a new user.
 *
 * <p>Contains the user's personal information and authentication
 * credentials required during the registration process.</p>
 */
public class Registro {

    private final String nombre;
    private final String apellidos;
    private final String email;
    private final String contrasena;
    private final String fechaNacimiento;

    /**
     * Creates a registration request with the specified user information.
     *
     * @param nombre the user's first name
     * @param apellidos the user's last name
     * @param email the user's email address
     * @param contrasena the user's password
     * @param fechaNacimiento the user's date of birth
     */
    public Registro(String nombre, String apellidos, String email, String contrasena, String fechaNacimiento) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.contrasena = contrasena;
        this.fechaNacimiento = fechaNacimiento;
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
     * Returns the user's last name.
     *
     * @return the user's last name
     */
    public String getApellidos() {
        return apellidos;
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
     * Returns the user's password.
     *
     * @return the user's password
     */
    public String getContrasena() {
        return contrasena;
    }

    /**
     * Returns the user's date of birth.
     *
     * @return the user's date of birth
     */
    public String getFechaNacimiento() {
        return fechaNacimiento;
    }
}
