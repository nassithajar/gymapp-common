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
 * Represents the authentication data sent to the server to log in a user.
 *
 * <p>Contains the credentials required to authenticate a user.</p>
 */
public class Login {

    private final String email;
    private final String contrasena;

    /**
     * Creates a login request with the specified credentials.
     *
     * @param email the user's email address
     * @param contrasena the user's password
     */
    public Login(String email, String contrasena) {
        this.email = email;
        this.contrasena = contrasena;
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
}
