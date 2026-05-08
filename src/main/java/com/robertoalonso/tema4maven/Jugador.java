package com.robertoalonso.tema4maven;

/**
 * Entidad que define las capacidades técnicas y datos de un futbolista.
 * * @author Roberto Alonso
 */
public class Jugador {
    private int dorsal;
    private String nombre;
    private int portero, defensa, regate, pase, tiro;

    /**
     * Inicializa un jugador con su ficha técnica completa (0-100).
     */
    public Jugador(int dorsal, String nombre, int portero, int defensa, int regate, int pase, int tiro) {
        this.dorsal = dorsal;
        this.nombre = nombre;
        this.portero = portero;
        this.defensa = defensa;
        this.regate = regate;
        this.pase = pase;
        this.tiro = tiro;
    }

    // Getters básicos (Autodocumentados por nombre)
    public String getNombre() { return nombre; }
    public int getDefensa() { return defensa; }
    public int getRegate() { return regate; }
    public int getPase() { return pase; }
    public int getTiro() { return tiro; }
    public int getPortero() { return portero; }

    /**
     * Modifica una estadística base aplicando un factor de azar del +/- 10%.
     * Este valor se usa para determinar el éxito de cada acción en el partido.
     * * @param valorBase Atributo técnico a evaluar.
     * @return Valor final ajustado aleatoriamente.
     */
    public double aplicarAleatoriedad(int valorBase) {
        double variacion = 0.9 + (Math.random() * 0.2);
        return valorBase * variacion;
    }
}