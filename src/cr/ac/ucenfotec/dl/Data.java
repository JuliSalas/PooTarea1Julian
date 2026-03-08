package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.Dispositivo;
import cr.ac.ucenfotec.bl.Mascota;
import cr.ac.ucenfotec.bl.RegistroUbicacion;
import java.util.ArrayList;

public class Data {
    private static ArrayList<Mascota> listaMascotas = new ArrayList();
    private static ArrayList<Dispositivo> listaDispositivos = new ArrayList();

    public static void registrarMascota(Mascota mascota) {
        listaMascotas.add(mascota);
    }

    public static ArrayList<Mascota> obtenerMascotas() {
        return listaMascotas;
    }

    public static void registrarDispositivo(Dispositivo dispositivo) {
        listaDispositivos.add(dispositivo);
    }

    public static ArrayList<Dispositivo> obtenerDispositivos() {
        return listaDispositivos;
    }

    public static Mascota buscarMascota(String identificador) {
        for(Mascota mascota : listaMascotas) {
            if (mascota.getIdentificador().equals(identificador)) {
                return mascota;
            }
        }

        return null;
    }

    public static Dispositivo buscarDispositivo(String codigo) {
        for(Dispositivo dispositivo : listaDispositivos) {
            if (dispositivo.getCodigoDispositivo().equals(codigo)) {
                return dispositivo;
            }
        }

        return null;
    }

    public static void asociarDispositivo(String idMascota, String codigoDispositivo) {
        Mascota mascotaEncontrada = null;
        Dispositivo dispositivoEncontrado = null;

        for(Mascota m : listaMascotas) {
            if (m.getIdentificador().equals(idMascota)) {
                mascotaEncontrada = m;
            }
        }

        for(Dispositivo d : listaDispositivos) {
            if (d.getCodigoDispositivo().equals(codigoDispositivo)) {
                dispositivoEncontrado = d;
            }
        }

        if (mascotaEncontrada != null && dispositivoEncontrado != null) {
            mascotaEncontrada.setDispositivo(dispositivoEncontrado);
            dispositivoEncontrado.setEstado("ASIGNADO");
            System.out.println("Dispositivo asociado correctamente");
        } else {
            System.out.println("Mascota o dispositivo no encontrado");
        }

    }

    public static void registrarUbicacion(String codigoDispositivo, RegistroUbicacion registro) {
        for(Dispositivo d : listaDispositivos) {
            if (d.getCodigoDispositivo().equals(codigoDispositivo)) {
                d.agregarRegistroUbicacion(registro);
                System.out.println("Ubicación registrada");
                return;
            }
        }

        System.out.println("Dispositivo no encontrado");
    }

    public static void consultarInformacion() {
        for(Mascota m : listaMascotas) {
            System.out.println("Mascota: " + m.getNombre());
            if (m.getDispositivo() != null) {
                Dispositivo d = m.getDispositivo();
                System.out.println("Dispositivo: " + d.getCodigoDispositivo());

                for(RegistroUbicacion r : d.getRegistroUbicacion()) {
                    System.out.println("Ubicacion: " + r.getInformacionUbicacion());
                    System.out.println("Fecha: " + String.valueOf(r.getFechaHora()));
                }
            } else {
                System.out.println("No tiene dispositivo asociado");
            }
        }

    }
}