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
 * Represents the response returned by the server.
 *
 * <p>Indicates whether the operation was successful and provides
 * error information or user data when available.</p>
 */
public class Respuesta {

    private boolean ok;
    private String error;
    private Usuario usuario;

    /**
     * Creates an empty server response.
     */
    public Respuesta() {}

    /**
     * Creates an error response with the specified message.
     *
     * @param mensaje the error message explaining why the operation failed
     * @return a new {@link Respuesta} instance representing an unsuccessful operation
     */
    public static Respuesta error(String mensaje) {
        Respuesta respuesta = new Respuesta();
        respuesta.ok = false;
        respuesta.error = mensaje;
        return respuesta;
    }

    /**
     * Indicates whether the operation was successful.
     *
     * @return {@code true} if the operation was successful;
     *         {@code false} otherwise
     */
    public boolean isOk() {
        return ok;
    }

    /**
     * Returns the error message associated with the response.
     *
     * @return the error message, or {@code null} if no error is present
     */
    public String getError() {
        return error;
    }

    /**
     * Returns the user associated with the response.
     *
     * @return the user information, or {@code null} if no user is present
     */
    public Usuario getUsuario() {
        return usuario;
    }
}
