package cr.ac.ucenfotec.bl;

import java.time.LocalDateTime;

public class RegistroUbicacion {
    private String identificador;
    private LocalDateTime fechaHora;
    private String informacionUbicacion;

    public RegistroUbicacion(String identificador, String informacionUbicacion) {
        this.identificador = identificador;
        this.fechaHora = LocalDateTime.now();
        this.informacionUbicacion = informacionUbicacion;
    }

    public String getIdentificador() {

        return this.identificador;
    }

    public LocalDateTime getFechaHora() {

        return this.fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getInformacionUbicacion() {

        return this.informacionUbicacion;
    }

    public void setInformacionUbicacion(String informacionUbicacion) {
        this.informacionUbicacion = informacionUbicacion;
    }

    public String toString() {
        String var10000 = this.identificador;
        return "RegistroUbicacion{id='" + var10000 + "', fechaHora=" + String.valueOf(this.fechaHora) + ", ubicacion='" + this.informacionUbicacion + "'}";
    }
}
