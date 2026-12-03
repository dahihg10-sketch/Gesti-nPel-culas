public class TablaHash {
    private static final int TAMANO = 127;
    private static final int PRIMO_SECUNDARIO = 113;

    private Elemento[] tabla;
    private boolean[] eliminado;
    private int[] colisionesPorPosicion;
    private int cantidadElementos;
    private int totalColisiones;

    public TablaHash() {
        this.tabla = new Elemento[TAMANO];
        this.eliminado = new boolean[TAMANO];
        this.colisionesPorPosicion = new int[TAMANO];
        this.cantidadElementos = 0;
        this.totalColisiones = 0;
    }

    // Primera función hash h1(k) - Original
    public int calcularIndice(String clave) {
        if (clave == null || clave.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "La clave no puede estar vacia"
            );
        }
        clave = clave.trim().toUpperCase();

        long hash = 0;

        for (int i = 0; i < clave.length(); i++) {
            hash = (hash * 31 + clave.charAt(i)) % TAMANO;
        }

        return (int) hash;
    }

    // Segunda función hash h2(k) para Doble Hashing
    private int calcularSegundoHash(String clave) {
        clave = clave.trim().toUpperCase();
        long hash = 0;

        for (int i = 0; i < clave.length(); i++) {
            hash = (hash * 17 + clave.charAt(i)) % PRIMO_SECUNDARIO;
        }

        return PRIMO_SECUNDARIO - (int) hash;
    }

    // Calcula el índice en el intento i: (h1(k) + i * h2(k)) % TAMANO
    private int calcularIndiceDobleHash(int h1, int h2, int intento) {
        return (int) (((long) h1 + (long) intento * h2) % TAMANO);
    }

    // 1. INSERTAR
    public boolean insertar(Elemento nuevo) {
        if (nuevo == null) {
            throw new IllegalArgumentException("El elemento no puede ser nulo");
        }
        if (cantidadElementos >= TAMANO) {
            return false; // Tabla llena
        }

        String clave = nuevo.getId();

        // Validar que no exista una clave duplicada antes de insertar
        if (buscar(clave) != null) {
            return false;
        }

        int h1 = calcularIndice(clave);
        int h2 = calcularSegundoHash(clave);
        int colisionesEnEstaInsercion = 0;

        for (int i = 0; i < TAMANO; i++) {
            int pos = calcularIndiceDobleHash(h1, h2, i);

            // Insertar si la celda está vacía o marcada como eliminada
            if (tabla[pos] == null || eliminado[pos]) {
                tabla[pos] = nuevo;
                eliminado[pos] = false;
                colisionesPorPosicion[pos] = colisionesEnEstaInsercion;
                cantidadElementos++;
                totalColisiones += colisionesEnEstaInsercion;
                return true;
            }
            colisionesEnEstaInsercion++;
        }

        return false;
    }

    // 2. BUSCAR
    public Elemento buscar(String clave) {
        int pos = buscarPosicion(clave);
        if (pos != -1) {
            return tabla[pos];
        }
        return null;
    }

    // Método auxiliar que devuelve el índice exacto donde está almacenado el elemento
    public int buscarPosicion(String clave) {
        if (clave == null || clave.trim().isEmpty()) {
            return -1;
        }

        int h1 = calcularIndice(clave);
        int h2 = calcularSegundoHash(clave);

        for (int i = 0; i < TAMANO; i++) {
            int pos = calcularIndiceDobleHash(h1, h2, i);

            // Si encontramos una celda nunca usada, el elemento no existe
            if (tabla[pos] == null && !eliminado[pos]) {
                return -1;
            }

            // Si está ocupada (no eliminada) y coincide el ID, lo encontramos
            if (tabla[pos] != null && !eliminado[pos] && tabla[pos].coincideId(clave)) {
                return pos;
            }
        }

        return -1;
    }

   
// 3. ACTUALIZAR
public boolean actualizar(String clave, String titulo,
    String director, String genero, int anio, int duracion,
    String clasificacion, String estado) {

    if (clave == null || clave.trim().isEmpty()) {
        return false;
    }

    Elemento existente = buscar(clave);

    if (existente == null) {
        return false;
    }

    existente.actualizarDatos(
        titulo, director, genero, anio, duracion,
        clasificacion, estado
    );

    return true;
}


    // 4. ELIMINAR
    public boolean eliminar(String clave) {
        int pos = buscarPosicion(clave);
        if (pos == -1) {
            return false;
        }

        tabla[pos] = null;
        eliminado[pos] = true; // Marca lógica para no romper búsquedas de colisiones posteriores
        colisionesPorPosicion[pos] = 0;
        cantidadElementos--;
        return true;
    }

    // --- Métodos de consulta para estadísticas e interfaz ---
    public int getTamano() {
        return TAMANO;
    }

    public int getCantidadElementos() {
        return cantidadElementos;
    }

    public int getTotalColisiones() {
        return totalColisiones;
    }

    public double getFactorCarga() {
        return (double) cantidadElementos / TAMANO;
    }

    public Elemento getElementoEnPosicion(int indice) {
        if (indice < 0 || indice >= TAMANO || eliminado[indice]) {
            return null;
        }
        return tabla[indice];
    }

    public int getColisionesEnPosicion(int indice) {
        if (indice < 0 || indice >= TAMANO) {
            return 0;
        }
        return colisionesPorPosicion[indice];
    }
    // Devuelve la posición de la película que tuvo más colisiones al insertarse
public int getPosicionConMasColisiones() {
    int mayor = 0;
    int posicionMayor = -1;

    for (int i = 0; i < TAMANO; i++) {
        if (tabla[i] != null && !eliminado[i]) {
            if (colisionesPorPosicion[i] > mayor) {
                mayor = colisionesPorPosicion[i];
                posicionMayor = i;
            }
        }
    }

    return posicionMayor;
}
}
