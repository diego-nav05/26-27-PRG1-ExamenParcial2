import java.util.Scanner;

public class Examen1 {
    public static void main(String[] args) {

        int[][] mundo = {
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 4, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 0, 1 },
                { 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 0, 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1 },
                { 1, 2, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 2, 2, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 1 },
                { 1, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 3, 3, 0, 0, 0, 2, 0, 0, 1, 0, 0, 2, 2, 2, 0, 0, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 0, 0, 0, 0, 0, 2, 0, 0, 4, 1 },
                { 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 },
                { 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 }
        };

        int[] posicionCampesino = { 7, 11 };

        int[][] posicionGallinas = { { 3, 4 }, { 1, 19 }, { 10, 2 }, { 12, 15 }, { 9, 15 } };

        String[] mosaicos = { " . ", "[#]", "^Y^", "~~~", "(U)" };

        final int FILAS = mundo.length;
        final int COLUMNAS = mundo[0].length;

        Scanner scanner = new Scanner(System.in);
        int[] turno = { 0 };
        boolean[] estaJugando = { true };

        do {
            imprimir(mundo, mosaicos, posicionCampesino, posicionGallinas, turno, FILAS, COLUMNAS);
            moverCampesino(scanner, mundo, posicionCampesino, turno, estaJugando, FILAS, COLUMNAS);
            capturarGallinas(posicionCampesino, posicionGallinas);
            moverGallinas(mundo, posicionCampesino, posicionGallinas, FILAS, COLUMNAS);
        } while (partidaEnCurso(estaJugando, posicionGallinas));

        mostrarFinal(mundo, mosaicos, posicionCampesino, posicionGallinas, turno, FILAS, COLUMNAS);

        scanner.close();
    }

    static boolean partidaEnCurso(boolean[] estaJugando, int[][] posicionGallinas) {
        return estaJugando[0] && !hanCapturadoTodas(posicionGallinas);
    }

    static int contarGallinasCapturadas(int[][] posicionGallinas) {
        int capturadas = 0;

        for (int gallina = 0; gallina < posicionGallinas.length; gallina++) {
            if (posicionGallinas[gallina][0] == -1) {
                capturadas++;
            }
        }

        return capturadas;
    }

    static boolean hanCapturadoTodas(int[][] posicionGallinas) {
        return contarGallinasCapturadas(posicionGallinas) == posicionGallinas.length;
    }

    static void mostrarFinal(int[][] mundo, String[] mosaicos, int[] posicionCampesino,
            int[][] posicionGallinas, int[] turno, int FILAS, int COLUMNAS) {
        if (hanCapturadoTodas(posicionGallinas)) {
            imprimir(mundo, mosaicos, posicionCampesino, posicionGallinas, turno, FILAS, COLUMNAS);
            System.out.println("¡Has capturado todas las gallinas en " + turno[0] + " turnos!");
        }
    }

    static void capturarGallinas(int[] posicionCampesino, int[][] posicionGallinas) {
        for (int gallina = 0; gallina < posicionGallinas.length; gallina++) {
            if (posicionGallinas[gallina][0] == posicionCampesino[0]
                    && posicionGallinas[gallina][1] == posicionCampesino[1]) {
                posicionGallinas[gallina][0] = -1;
                posicionGallinas[gallina][1] = -1;
            }
        }
    }

    static void moverGallinas(int[][] mundo, int[] posicionCampesino, int[][] posicionGallinas,
            int FILAS, int COLUMNAS) {
        for (int gallina = 0; gallina < posicionGallinas.length; gallina++) {
            int filaAnterior = posicionGallinas[gallina][0];
            int columnaAnterior = posicionGallinas[gallina][1];

            int direccion = (int) (Math.random() * 5);

            if (direccion == 0) {
                posicionGallinas[gallina][0]--;
            }
            if (direccion == 1) {
                posicionGallinas[gallina][0]++;
            }
            if (direccion == 2) {
                posicionGallinas[gallina][1]--;
            }
            if (direccion == 3) {
                posicionGallinas[gallina][1]++;
            }

            int filaNueva = posicionGallinas[gallina][0];
            int columnaNueva = posicionGallinas[gallina][1];

            boolean dentroDelMundo = filaNueva >= 0 && filaNueva < FILAS
                    && columnaNueva >= 0 && columnaNueva < COLUMNAS;

            boolean puedePasar = false;
            if (dentroDelMundo) {
                int mosaico = mundo[filaNueva][columnaNueva];
                puedePasar = mosaico == 0 || mosaico == 3 || mosaico == 4;
            }

            if (puedePasar && mundo[filaNueva][columnaNueva] == 4) {
                int filaOrigenTobogan = filaNueva;
                int columnaOrigenTobogan = columnaNueva;

                for (int fila = 0; fila < FILAS; fila++) {
                    for (int columna = 0; columna < COLUMNAS; columna++) {
                        if (mundo[fila][columna] == 4
                                && (fila != filaOrigenTobogan || columna != columnaOrigenTobogan)) {
                            filaNueva = fila;
                            columnaNueva = columna;
                        }
                    }
                }

                posicionGallinas[gallina][0] = filaNueva;
                posicionGallinas[gallina][1] = columnaNueva;
            }

            if (filaNueva == posicionCampesino[0] && columnaNueva == posicionCampesino[1]) {
                puedePasar = false;
            }

            for (int otraGallina = 0; otraGallina < posicionGallinas.length; otraGallina++) {
                if (otraGallina != gallina && posicionGallinas[otraGallina][0] == filaNueva
                        && posicionGallinas[otraGallina][1] == columnaNueva) {
                    puedePasar = false;
                }
            }

            if (!puedePasar) {
                posicionGallinas[gallina][0] = filaAnterior;
                posicionGallinas[gallina][1] = columnaAnterior;
            }
        }
    }

    static void moverCampesino(Scanner scanner, int[][] mundo, int[] posicionCampesino, int[] turno,
            boolean[] estaJugando, int FILAS, int COLUMNAS) {
        System.out.print("Movimiento (W/A/S/D, Q para salir): ");
        String tecla = scanner.nextLine();
        turno[0]++;

        int filaAnterior = posicionCampesino[0];
        int columnaAnterior = posicionCampesino[1];

        if (tecla.equalsIgnoreCase("q")) {
            estaJugando[0] = false;
        }
        if (tecla.equalsIgnoreCase("w")) {
            posicionCampesino[0]--;
        }
        if (tecla.equalsIgnoreCase("s")) {
            posicionCampesino[0]++;
        }
        if (tecla.equalsIgnoreCase("a")) {
            posicionCampesino[1]--;
        }
        if (tecla.equalsIgnoreCase("d")) {
            posicionCampesino[1]++;
        }

        boolean dentroDelMundo = posicionCampesino[0] >= 0 && posicionCampesino[0] < FILAS
                && posicionCampesino[1] >= 0 && posicionCampesino[1] < COLUMNAS;

        boolean puedePasar = false;
        if (dentroDelMundo) {
            int mosaico = mundo[posicionCampesino[0]][posicionCampesino[1]];
            puedePasar = mosaico == 0 || mosaico == 4;
        }

        if (!puedePasar) {
            posicionCampesino[0] = filaAnterior;
            posicionCampesino[1] = columnaAnterior;
        }
    }

    static void imprimir(int[][] mundo, String[] mosaicos, int[] posicionCampesino,
            int[][] posicionGallinas, int[] turno, int FILAS, int COLUMNAS) {
        limpiarPantalla();
        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {
                String celda = mosaicos[mundo[fila][columna]];

                for (int gallina = 0; gallina < posicionGallinas.length; gallina++) {
                    if (posicionGallinas[gallina][0] == fila && posicionGallinas[gallina][1] == columna) {
                        celda = " G ";
                    }
                }

                if (posicionCampesino[0] == fila && posicionCampesino[1] == columna) {
                    celda = "_0_";
                }

                System.out.print(celda);
            }
            System.out.println();
        }
        System.out.println("Turno " + turno[0] + " | Gallinas capturadas: "
                + contarGallinasCapturadas(posicionGallinas) + "/"
                + posicionGallinas.length);
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
