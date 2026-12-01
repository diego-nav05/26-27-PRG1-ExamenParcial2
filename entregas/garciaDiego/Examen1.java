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
        boolean estaJugando = true;
        int turno = 0;
        int gallinasCapturadas = 0;

        do {
            imprimir(mundo, posicionCampesino, posicionGallinas, mosaicos, FILAS, COLUMNAS, turno,
                    gallinasCapturadas);
            estaJugando = moverCampesino(scanner, mundo, posicionCampesino, FILAS, COLUMNAS);
            gallinasCapturadas += capturarGallinas(posicionCampesino, posicionGallinas);
            if (gallinasCapturadas == posicionGallinas.length) {
                estaJugando = false;
            }
            moverGallinas(mundo, posicionGallinas, posicionCampesino, FILAS, COLUMNAS);
            turno++;
        } while (estaJugando);

        if (gallinasCapturadas == posicionGallinas.length) {
            imprimir(mundo, posicionCampesino, posicionGallinas, mosaicos, FILAS, COLUMNAS, turno,
                    gallinasCapturadas);
            System.out.println("¡Has capturado todas las gallinas en " + turno + " turnos!");
        }

        scanner.close();
    }

    static int capturarGallinas(int[] posicionCampesino, int[][] posicionGallinas) {
        int capturadasEsteTurno = 0;

        for (int gallina = 0; gallina < posicionGallinas.length; gallina++) {
            if (posicionGallinas[gallina][0] == posicionCampesino[0]
                    && posicionGallinas[gallina][1] == posicionCampesino[1]) {
                posicionGallinas[gallina][0] = -1;
                posicionGallinas[gallina][1] = -1;
                capturadasEsteTurno++;
            }
        }

        return capturadasEsteTurno;
    }

    static void moverGallinas(int[][] mundo, int[][] posicionGallinas, int[] posicionCampesino,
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

    static boolean moverCampesino(Scanner scanner, int[][] mundo, int[] posicionCampesino, int FILAS, int COLUMNAS) {
        System.out.print("Movimiento (W/A/S/D, Q para salir): ");
        String tecla = scanner.nextLine();

        int filaAnterior = posicionCampesino[0];
        int columnaAnterior = posicionCampesino[1];

        if (tecla.equalsIgnoreCase("q")) {
            return false;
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

        return true;
    }

    static void imprimir(int[][] mundo, int[] posicionCampesino, int[][] posicionGallinas,
            String[] mosaicos, int FILAS, int COLUMNAS, int turno, int gallinasCapturadas) {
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
        System.out.println("Turno " + turno + " | Gallinas capturadas: " + gallinasCapturadas + "/"
                + posicionGallinas.length);
    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
