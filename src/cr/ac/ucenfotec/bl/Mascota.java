package cr.ac.ucenfotec.bl;

public class Mascota {
    private String identificador;
    private String nombre;
    private String tipoAnimal;
    private String estado;
    private Dispositivo dispositivo;

    public Mascota(String identificador, String nombre, String tipoAnimal, String estado, Dispositivo dispositivo) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.tipoAnimal = tipoAnimal;
        this.estado = "ACTIVA";
        this.dispositivo = null;
    }

    public String getIdentificador() {

        return this.identificador;
    }

    public String getNombre() {

        return this.nombre;
    }

    public void setNombre(String nombre) {

        this.nombre = nombre;
    }

    public String getTipoAnimal() {

        return this.tipoAnimal;
    }

    public void setTipoAnimal(String tipoAnimal) {

        this.tipoAnimal = tipoAnimal;
    }

    public String getEstado() {

        return this.estado;
    }

    public void setEstado(String estado) {

        this.estado = estado;
    }

    public Dispositivo getDispositivo() {

        return this.dispositivo;
    }

    public void setDispositivo(Dispositivo dispositivo) {

        this.dispositivo = dispositivo;
    }

    public String toString() {
        String var10000 = this.identificador;
        return "Mascota{ID='" + var10000 + "', Nombre='" + this.nombre + "', Tipo='" + this.tipoAnimal + "', Estado='" + this.estado + "', dispositivo=" + String.valueOf(this.dispositivo) + "}";
    }
}