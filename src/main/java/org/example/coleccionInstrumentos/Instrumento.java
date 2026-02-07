package org.example.coleccionInstrumentos;

public class Instrumento {
    private int clave;
    private String nombre;
    private String autor;
    private String cita;
    private boolean confiabilidad;
    private boolean evaluacion;
    private Tipo tipo;
    private Condicion condicion;
    private Forma forma;

    public enum Tipo {
        IDENTIFICAR,
        TRATAR;
    }

    public enum Condicion {
        ESTRES,
        ANSIEDAD,
        AMBOS
    }

    public enum Forma {
        TEST,
        ESCALA,
        CUESTIONARIO
    }

    public Instrumento(int clave, String nombre, String autor,
                       Tipo tipo, Condicion condicion, Forma forma, boolean confiabilidad,
                       boolean evaluacion, String cita) {
        this.clave = clave;
        this.nombre = nombre;
        this.autor = autor;
        this.tipo = tipo;
        this.condicion = condicion;
        this.forma = forma;
        this.confiabilidad = confiabilidad;
        this.evaluacion = evaluacion;
        this.cita = cita;

    }

    //GETS
    public int getClave() { return clave; }

    public String getNombre() { return nombre; }

    public String getAutor() { return autor; }

    public Tipo getTipo() { return tipo; }

    public Condicion getCondicion() { return condicion; }

    public Forma getForma() { return forma; }

    public boolean esConfiable() { return confiabilidad; }

    public boolean esEvaluable() { return evaluacion;}

    public String getCita() { return cita; }

    //SETS
    public void setClave(int clave) { this.clave = clave; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public void setAutor(String autor) { this.autor = autor; }

    public void setTipo(Tipo tipo) { this.tipo = tipo; }

    public void setCondicion(Condicion condicion) { this.condicion = condicion; }

    public void setForma(Forma forma) { this.forma = forma; }

    public void setConfiabilidad(boolean confiabilidad) { this.confiabilidad = confiabilidad; }

    public void setEvaluacion(boolean evaluacion) { this.evaluacion = evaluacion; }

    public void setCita(String cita) { this.cita = cita; }

    @Override
    public String toString() {
        return "Clave: " + clave +
                "\nNombre: " + nombre +
                "\nAutor: " + autor +
                "\nTipo: " + tipo +
                "\nCondición: " + condicion +
                "\nForma: " + forma +
                "\nConfiabilidad: " + confiabilidad +
                "\nEvaluación: " + evaluacion +
                "\nCita: " + cita;
    }

}
