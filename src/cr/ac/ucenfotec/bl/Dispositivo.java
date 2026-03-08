package cr.ac.ucenfotec.bl;

import java.util.ArrayList;

public class Dispositivo {
    private String codigoDispositivo;
    private String estado;
    private String Ubicaciones;
    private ArrayList<RegistroUbicacion> registroUbicacion;

    public Dispositivo(String codigoDispositivo) {
        this.codigoDispositivo = codigoDispositivo;
        this.estado = "DISPONIBLE";
        this.registroUbicacion = new ArrayList();
    }

    public String getCodigoDispositivo() {

        return this.codigoDispositivo;
    }

    public String getEstado() {

        return this.estado;
    }

    public void setEstado(String estado) {

        this.estado = estado;
    }

    public ArrayList<RegistroUbicacion> getRegistroUbicacion() {

        return this.registroUbicacion;
    }

    public void agregarRegistroUbicacion(RegistroUbicacion registro) {

        this.registroUbicacion.add(registro);
    }
}