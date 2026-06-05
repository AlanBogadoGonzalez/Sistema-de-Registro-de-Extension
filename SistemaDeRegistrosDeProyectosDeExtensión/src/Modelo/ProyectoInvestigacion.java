
package Modelo;

public class ProyectoInvestigacion extends Proyecto {
    // Atributo
    private String lineaInvestigacion;

    // Constructor
    public ProyectoInvestigacion(String titulo, String responsable, int duracionMeses, boolean reqFin, String monto, String fuente, String linea) {
        super(titulo, responsable, duracionMeses, reqFin, monto, fuente);
        this.lineaInvestigacion = linea;
    }

    @Override
    public String generarResumen() {
        return "Proyecto de Investigación: " + getTitulo() + " | Resp: " + getResponsable() + " | Duración: " + getDuracionMeses() + " hs | Línea: " + 
                lineaInvestigacion + obtenerDatosFinanciacion();
    }
}