package com.robertoalonso.tema4maven;

import net.datafaker.Faker;
import java.util.Random;

/**
 * Clase principal que contiene el motor de simulación del partido.
 * Gestiona el control del tiempo real, la creación de plantillas y la lógica de juego.
 */
public class Main {
    /** Duración total del encuentro en milisegundos (3 minutos).
     */
    private static final int DURACION_MS = 180000;
    private Equipo equipoA, equipoB;
    private Pelota pelota;
    private Narrador narrador;
    private Random random = new Random();

    /**
     * Constructor de la clase. Inicializa los equipos utilizando Faker para
     * la generación de nombres y prepara el objeto pelota y narrador.
     */
    public Main() {
        Faker faker = new Faker();
        this.equipoA = generarEquipo(faker, "DAW");
        this.equipoB = generarEquipo(faker, "DAM");
        this.pelota = new Pelota();
        this.narrador = new Narrador();
    }

    /**
     * Genera un equipo completo con 11 jugadores cuyas estadísticas se
     * asignan de forma aleatoria entre 0 y 100.
     * @param faker Instancia de DataFaker para nombres.
     * @param nombre Nombre del equipo.
     * @return Objeto Equipo con su array de jugadores completo.
     */
    private Equipo generarEquipo(Faker faker, String nombre) {
        Equipo e = new Equipo(nombre);
        for (int i = 0; i < 11; i++) {
            e.getJugadores()[i] = new Jugador(i + 1, faker.name().fullName(),
                    random.nextInt(101), random.nextInt(101), random.nextInt(101),
                    random.nextInt(101), random.nextInt(101));
        }
        return e;
    }

    /**
     * Ejecuta el ciclo de vida del partido. Controla el cronómetro mediante
     * System.currentTimeMillis() y detiene el hilo entre jugadas.
     * @throws InterruptedException Si ocurre un error durante la pausa del hilo.
     */
    public void iniciarPartido() throws InterruptedException {
        long tiempoInicio = System.currentTimeMillis();

        // Sorteo inicial
        if (random.nextBoolean()) pelota.cambiarPosesion(equipoA, 0);
        else pelota.cambiarPosesion(equipoB, 0);

        narrador.narrarAccion("¡Comienza el partido! Saca el " + pelota.equipoActual.getNombre());

        while (System.currentTimeMillis() - tiempoInicio < DURACION_MS) {
            ejecutarTurno();
            Thread.sleep(2000);
        }

        narrador.marcadorFinal(equipoA, equipoB);
    }

    /**
     * Lógica de cada turno. Selecciona al atacante y determina su rival
     * mediante el cálculo de índice inverso (10 - i).
     */
    private void ejecutarTurno() {
        Jugador atacante = pelota.equipoActual.getJugadores()[pelota.indiceJugador];
        Equipo equipoRival = (pelota.equipoActual == equipoA) ? equipoB : equipoA;

        // Lógica de índice inverso
        int indiceRival = 10 - pelota.indiceJugador;
        Jugador defensor = equipoRival.getJugadores()[indiceRival];

        // Decidir acción
        int accion;
        if (pelota.indiceJugador == 10) accion = 2; // Solo tiro
        else if (pelota.indiceJugador < 7) accion = random.nextInt(2); // Pase o Regate
        else accion = random.nextInt(3); // Pase, Regate o Tiro

        switch (accion) {
            case 0 -> procesarPase(atacante, defensor, equipoRival);
            case 1 -> procesarRegate(atacante, defensor, equipoRival);
            case 2 -> procesarTiro(atacante, equipoRival);
        }
    }

    /**
     * Procesa un pase comparando el atributo Pase del atacante con la Defensa rival.
     */
    private void procesarPase(Jugador at, Jugador def, Equipo rival) {
        if (at.aplicarAleatoriedad(at.getPase()) > def.aplicarAleatoriedad(def.getDefensa())) {
            narrador.narrarAccion(at.getNombre() + " pasa el balón con éxito.");
            pelota.indiceJugador++;
        } else {
            narrador.narrarAccion(def.getNombre() + " intercepta el pase de " + at.getNombre());
            pelota.cambiarPosesion(rival, 10 - pelota.indiceJugador);
        }
    }

    /**
     * Procesa un regate exitoso (avanza posición) o un robo (cambia posesión).
     */
    private void procesarRegate(Jugador at, Jugador def, Equipo rival) {
        if (at.aplicarAleatoriedad(at.getRegate()) > def.aplicarAleatoriedad(def.getDefensa())) {
            narrador.narrarAccion(at.getNombre() + " deja atrás a su rival con un regate increíble.");
            pelota.indiceJugador++;
        } else {
            narrador.narrarAccion(at.getNombre() + " pierde el balón intentando regatear a " + def.getNombre());
            pelota.cambiarPosesion(rival, 10 - pelota.indiceJugador);
        }
    }

    /**
     * Resuelve el tiro a puerta aplicando la fórmula de penalización por distancia
     * y enfrentando al atacante contra el portero (índice 0) del rival.
     */
    private void procesarTiro(Jugador at, Equipo rival) {
        double tiroCalc = at.getTiro() * (1 - (10 - pelota.indiceJugador) * 0.10);
        Jugador portero = rival.getJugadores()[0];

        if (at.aplicarAleatoriedad((int)tiroCalc) > portero.aplicarAleatoriedad(portero.getPortero())) {
            narrador.narrarAccion("¡GOOOOL de " + at.getNombre() + " para el " + pelota.equipoActual.getNombre() + "!");
            pelota.equipoActual.anotarGol();
            pelota.cambiarPosesion(rival, 0);
        } else {
            narrador.narrarAccion("¡Paradón de " + portero.getNombre() + "! El portero evita el gol.");
            pelota.cambiarPosesion(rival, 0);
        }
    }

    /**
     * Punto de entrada de la aplicación.
     * @param args Argumentos de consola (no utilizados).
     * @throws InterruptedException Excepción por interrupción del hilo.
     */
    public static void main(String[] args) throws InterruptedException {
        new Main().iniciarPartido();
    }
}