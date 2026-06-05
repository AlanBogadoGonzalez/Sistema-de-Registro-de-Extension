
package Modelo;

import java.io.Serializable;

public abstract class Proyecto implements Serializable {
    // Atributos
    private String titulo;
    private String responsable;
    private int duracionMeses;
    
    // Atributos dinámicos de financiación
    private boolean requiereFinanciacion;
    private String montoSolicitado;
    private String fuenteFinanciadora;

    // Constructor
    public Proyecto(String titulo, String responsable, int duracionMeses, boolean requiereFinanciacion, String montoSolicitado, String fuenteFinanciadora) {
        this.titulo = titulo;
        this.responsable = responsable;
        this.duracionMeses = duracionMeses;
        this.requiereFinanciacion = requiereFinanciacion;
        this.montoSolicitado = montoSolicitado;
        this.fuenteFinanciadora = fuenteFinanciadora;
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getResponsable() { return responsable; }
    public int getDuracionMeses() { return duracionMeses; }

    // Método que formatea la parte de financiación si existe
    protected String obtenerDatosFinanciacion() {
        if (requiereFinanciacion) { return " | Financiación: " + montoSolicitado + " Gs. (" + fuenteFinanciadora + ")"; }
        return " | Sin financiación externa";
    }

    // Método abstracto
    public abstract String generarResumen();
}