package es.upm.aled.ejerciciostema2.ej22;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ejercicio2 {
	/*
	 * Puzle de fichas: esto es un juego de puzle que se juega con un tablero de 15
	 * posiciones distribuidas en un triangulo equilátero. Inicialmente hay fichas
	 * en todas las posiciones menos en una. Un movimiento debe hacerse haciendo
	 * saltar una ficha sobre otra contigua, de manera que la ficha que salta vaya a
	 * un hueco y la ficha saltada se retira y deja hueco. También queda un hueco
	 * en la posición que ocupaba la ficha que salta. El objetivo es dejar el menor
	 * número de fichas hasta que no se puedan mover mas fichas.
	 */
	
    static final int SIZE = 7; // Número de filas
    static boolean[][] tablero = new boolean[SIZE][];
    static int maxHuecos = 0;

    static class Movimiento {
        int origenI, origenJ;
        int saltoI, saltoJ;
        int destinoI, destinoJ;

        Movimiento(int oi, int oj, int si, int sj, int di, int dj) {
            origenI = oi; origenJ = oj;
            saltoI = si; saltoJ = sj;
            destinoI = di; destinoJ = dj;
        }
    }

    public static void main(String[] args) {
        inicializarTablero();
        tablero[3][1] = false; // Ejemplo: hueco inicial
        resolver();
        System.out.println("Máximo número de huecos alcanzado: " + maxHuecos);
    }

    static void inicializarTablero() {
        for (int i = 0; i < SIZE; i++) {
            tablero[i] = new boolean[i + 1];
            Arrays.fill(tablero[i], true);
        }
    }

    static boolean resolver() {
        List<Movimiento> saltos = calcularSaltosPosibles();
        if (saltos.isEmpty()) {
            int huecos = contarHuecos();
            if (huecos > maxHuecos) {
                maxHuecos = huecos;
                return true;
            } else {
                return false;
            }
        }

        for (Movimiento m : saltos) {
            aplicarMovimiento(m);
            if (!resolver()) {
                deshacerMovimiento(m);
            }
        }
        return true;
    }

    static List<Movimiento> calcularSaltosPosibles() {
        List<Movimiento> movimientos = new ArrayList<>();
        int[][] direcciones = {
            {0, -2, 0, -1}, // A
            {0, 2, 0, 1},   // B
            {-2, -2, -1, -1}, // C
            {2, 0, 1, 0},   // D
            {-2, 0, -1, 0}, // E
            {2, 2, 1, 1}    // F
        };

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                if (!tablero[i][j]) continue; // No hay ficha
                for (int[] dir : direcciones) {
                    int si = i + dir[2], sj = j + dir[3];
                    int di = i + dir[0], dj = j + dir[1];
                    if (esValido(i, j) && esValido(si, sj) && esValido(di, dj)) {
                        if (tablero[si][sj] && !tablero[di][dj]) {
                            movimientos.add(new Movimiento(i, j, si, sj, di, dj));
                        }
                    }
                }
            }
        }
        return movimientos;
    }

    static boolean esValido(int i, int j) {
        return i >= 0 && i < SIZE && j >= 0 && j < tablero[i].length;
    }

    static void aplicarMovimiento(Movimiento m) {
        tablero[m.origenI][m.origenJ] = false;
        tablero[m.saltoI][m.saltoJ] = false;
        tablero[m.destinoI][m.destinoJ] = true;
    }

    static void deshacerMovimiento(Movimiento m) {
        tablero[m.origenI][m.origenJ] = true;
        tablero[m.saltoI][m.saltoJ] = true;
        tablero[m.destinoI][m.destinoJ] = false;
    }

    static int contarHuecos() {
        int huecos = 0;
        for (int i = 0; i < SIZE; i++) {
            for (boolean celda : tablero[i]) {
                if (!celda) huecos++;
            }
        }
        return huecos;
    }
}
