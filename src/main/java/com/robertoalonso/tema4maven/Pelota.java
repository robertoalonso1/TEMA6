package com.robertoalonso.tema4maven;

/**
 * Gestiona la ubicación física del balón y la posesión actual.
 * Funciona como el puntero de estado del simulador.
 */
class Pelota {
    /** Equipo que controla el balón actualmente. */
    public Equipo equipoActual;
    /** Índice (0-10) del jugador poseedor dentro del array de su equipo. */
    public int indiceJugador;

    /**
     * Actualiza el estado de la posesión.
     * @param nuevoEquipo El equipo que toma el control.
     * @param nuevoIndice La posición del jugador en el campo.
     */
    public void cambiarPosesion(Equipo nuevoEquipo, int nuevoIndice) {
        this.equipoActual = nuevoEquipo;
        this.indiceJugador = nuevoIndice;
    }
}