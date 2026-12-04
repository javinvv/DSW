package com.cifpcesarmanrique.Personajes.models;

/**
 * BASIC  -> solo puede ver personajes.
 * MEDIUM -> puede crear personajes y editar/eliminar SOLO los que ha creado.
 * ADMIN  -> puede hacerlo todo.
 */
public enum Role {
    BASIC, MEDIUM, ADMIN
}
