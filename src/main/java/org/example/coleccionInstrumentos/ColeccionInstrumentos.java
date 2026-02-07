package org.example.coleccionInstrumentos;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class ColeccionInstrumentos {
    private ArrayList<Instrumento> coleccion;

    public ColeccionInstrumentos() {
        coleccion = new ArrayList<>();
    }

    public ColeccionInstrumentos(ArrayList<Instrumento> coleccion) {
        this.coleccion = coleccion;
    }

    public ArrayList<Instrumento> getColeccion() { return coleccion; }

    public void setColeccion(ArrayList<Instrumento> coleccion) {
        this.coleccion = coleccion;
    }

    public void agregarInstrumento(Instrumento instrumento) {
        coleccion.add(instrumento);
    }

    public int getSize(){ return coleccion.size(); }

    public ArrayList<Instrumento> consultarPorAutor(String Autor) {
        return (ArrayList<Instrumento>) coleccion.stream().
                filter(i -> i.getAutor().equals(Autor)).
                collect(Collectors.toList());
    }

    public ArrayList<Instrumento> consultarPorTipo(Instrumento.Tipo tipo) {
        return (ArrayList<Instrumento>) coleccion.stream().
                filter(i -> i.getTipo() == tipo).
                collect(Collectors.toList());
    }

    public ArrayList<Instrumento> consultarPorCondicionEvaluacion(
            Instrumento.Condicion condicion, boolean evaluable) {

        return coleccion.stream()
                .filter(i -> i.getCondicion() == condicion)
                .filter(i -> i.esEvaluable() == evaluable)
                .collect(Collectors.toCollection(ArrayList::new));
    }


    public ArrayList<Instrumento> consultarPorForma(Instrumento.Forma forma) {
        return (ArrayList<Instrumento>) coleccion.stream().
                filter(i-> i.getForma() == forma).collect(Collectors.toList());
    }


    public ArrayList<Instrumento> consultarPorCondicion(Instrumento.Condicion condicion){
        return (ArrayList<Instrumento>) coleccion.stream().
                filter(i-> i.getCondicion() == condicion).collect(Collectors.toList());
    }

    public ArrayList<Instrumento> consultarPorValidez(){
        return (ArrayList<Instrumento>) coleccion.stream().
                filter(i-> i.esEvaluable()).collect(Collectors.toList());
    }

    public ArrayList<Instrumento> consultarPorConfiabilidad(){
        return (ArrayList<Instrumento>) coleccion.stream().
                filter(i-> i.esConfiable()).collect(Collectors.toList());
    }

    public ArrayList<Instrumento> ordenarPorClave(){
        coleccion.sort((a1, a2) -> Integer.compare(a1.getClave(), a2.getClave()) );
        return coleccion;
    }

    public ArrayList<Instrumento>  ordenarPorPrimerAutor(){
        coleccion.sort((a1,a2)-> a1.getAutor().compareToIgnoreCase(a2.getAutor()));
        return coleccion;
    }

}