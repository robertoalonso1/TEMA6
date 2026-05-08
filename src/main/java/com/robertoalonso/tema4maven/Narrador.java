package com.robertoalonso.tema4maven;

/**
 * Responsable de la salida por consola de los eventos del juego.
 * Centraliza las cadenas de texto para la inmersión del usuario.
 */
class Narrador {
    /**
     * Imprime un mensaje narrativo sobre una acción ocurrida.
     * @param mensaje Texto descriptivo de la jugada.
     */
    public void narrarAccion(String mensaje) {
        System.out.println("[COMENTARISTA]: " + mensaje);
    }

    /**
     * Muestra el resumen final del encuentro.
     * @param e1 Primer equipo.
     * @param e2 Segundo equipo.
     */
    public void marcadorFinal(Equipo e1, Equipo e2) {
        System.out.println("\n--- FIN DEL PARTIDO ---");
        System.out.println(e1.getNombre() + " " + e1.getGoles() + " - " + e2.getGoles() + " " + e2.getNombre());
    }
}