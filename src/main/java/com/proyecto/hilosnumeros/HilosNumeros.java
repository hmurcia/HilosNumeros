package com.proyecto.hilosnumeros;

class Consola {
    public static void clrscr() {
        System.out.print("\033[2J");  // Limpiar pantalla
    }
    public static void clreol() {
        System.out.print("\033[2J");  // Limpiar hasta final de la linea actual
    }
    public static void clreos() {
        System.out.print("\033[2J");  // Limpiar hasta final de la pantalla
    }
    public static void gotoxy(int col, int row) {
        System.out.print("\033[" + row + ";" + col + "H");// Texto en fila row columna col
    }
    public static void print(String msg, int col, int row) {
        gotoxy(col, row);
        System.out.print(msg);
    }
}

class Proceso extends Thread {
    protected int max = 0;
    protected int wait = 0;

    Proceso(int max, int wait) {
        this.max = max;
        this.wait = wait;
    }
}

class Naturales extends Proceso {
    Naturales(int max, int wait) {
        super(max, wait);
    }
    public void run() {
        Consola.print("Natural:", 10, 15);
        for (int i = 1; i <= max; i++) {
            Consola.print("" + i, 19, 15);
            try { Thread.sleep(wait); } catch (InterruptedException e) { }
        }
    }
}

class Cuadrados extends Proceso {
    Cuadrados(int max, int wait) {
        super(max, wait);
    }
    public void run() {
        Consola.print("Cuadrado: ", 10, 16);
        for (int i = 1; i <= max; i++) {
            Consola.print(""+ i * i, 20, 16);
            try { Thread.sleep(wait); } catch (InterruptedException e) { }
        }
    }
}

class Cubos extends Proceso {
    Cubos(int max, int wait) {
        super(max, wait);
    }
    public void run() {
        Consola.print("Cubo:", 10, 17);
        for (int i = 1; i <= max; i++) {
            Consola.print("" + (i * i * i), 16, 17);
            try { Thread.sleep(wait); } catch (InterruptedException e) { }
        }
    }
}

public class HilosNumeros {
    public static void main(String[] args) {
        final int TOPE = 10000;
        final int WAIT = 1500;
        Naturales h1 = new Naturales(TOPE, WAIT);
        Cuadrados h2 = new Cuadrados(TOPE, WAIT);
        Cubos h3 = new Cubos(TOPE, WAIT);

        Consola.clrscr();
        h1.start();
        h2.start();
        h3.start();
    }
}