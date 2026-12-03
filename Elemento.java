public class Elemento {
    private String id;
    private String titulo;
    private String director;
    private String genero;
    private int anio;
    private int duracion;
    private String clasificacion;
    private String estado;

    public Elemento(String id, String titulo, String director, String genero, int anio, int duracion, String clasificacion, String estado) {
        setId(id);
        setTitulo(titulo);
        setDirector(director);
        setGenero(genero);
        setAnio(anio);
        setDuracion(duracion);
        setClasificacion(clasificacion);
        setEstado(estado);

    }

    private String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "El campo " + campo + " no puede estar vacio");
        }
        return valor.trim();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = validarTexto(id, "ID").toUpperCase();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = validarTexto(titulo, "titulo");
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = validarTexto(director, "director");
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = validarTexto(genero, "genero");
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio <= 0) {
            throw new IllegalArgumentException("El anio debe ser mayor a 0");
        }
        this.anio = anio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        if (duracion <= 0) {
            throw new IllegalArgumentException("La duracion debe ser mayor a 0");
        }
        this.duracion = duracion;
    }

    public String getClasificacion(){
        return clasificacion;
    }

    public void setClasificacion(String clasificacion){
        this.clasificacion = 
        validarTexto(clasificacion, "clasificacion");
    }

    public String getEstado(){
        return estado;
    
    }

    public void setEstado(String estado){
        this.estado = validarTexto(estado, "estado");
    }


    public boolean coincideId(String clave) {
        if (clave == null || clave.trim().isEmpty()) {
            return false;
        }
        return this.id.equals(clave.trim().toUpperCase());
    }

    public void actualizarDatos(String titulo, String director, String genero, int anio, int duracion, String clasificacion, String estado) {
        setTitulo(titulo);
        setDirector(director);
        setGenero(genero);
        setAnio(anio);
        setDuracion(duracion);
        setClasificacion(clasificacion);
        setEstado(estado);
    }

    public String[] aFilaTabla() {
        return new String[] {
                id,
                titulo,
                director,
                genero,
                String.valueOf(anio),
                String.valueOf(duracion),
                getClasificacion(),
                getEstado()
        };
    }

   @Override
    public String toString() {

        return "ID: " + id
                + " | Titulo: " + titulo
                + " | Director: " + director
                + " | Genero: " + genero
                + " | Anio: " + anio
                + " | Duracion: " + duracion + " min"
                + " | Clasificacion: " + clasificacion
                + " | Estado: " + estado;
    }
}
