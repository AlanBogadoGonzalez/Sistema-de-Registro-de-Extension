
package Modelo;

public class ProyectoSocial extends Proyecto {
    // Atributo
    private String comunidadBeneficiada;

    // Constructor
    public ProyectoSocial(String titulo, String responsable, int duracionMeses, boolean reqFin, String monto, String fuente, String comunidad) {
        super(titulo, responsable, duracionMeses, reqFin, monto, fuente);
        this.comunidadBeneficiada = comunidad;
    }

    @Override
    public String generarResumen() {
        return "Proyecto de Social: " + getTitulo() + " | Resp: " + getResponsable() + " | Duración: " + getDuracionMeses() + " hs | Comunidad: " + 
                comunidadBeneficiada + obtenerDatosFinanciacion();
    }
}
