package com.robertoalonso.tema4maven;

/**
 * Representa un equipo de fútbol.
 */
class Equipo {
    private String nombre;
    private Jugador[] jugadores = new Jugador[11];
    private int goles = 0;

    public Equipo(String nombre) { this.nombre = nombre; }
    public String getNombre() { return nombre; }
    public Jugador[] getJugadores() { return jugadores; }
    public int getGoles() { return goles; }
    public void anotarGol() { this.goles++; }
}