package cr.ac.ucenfotec.ul;

import cr.ac.ucenfotec.bl.Dispositivo;
import cr.ac.ucenfotec.bl.Mascota;
import cr.ac.ucenfotec.bl.RegistroUbicacion;
import cr.ac.ucenfotec.dl.Data;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    static BufferedReader br;

    public static void main(String[] args) throws Exception {
        int opcion = 0;

        while(opcion != 6) {
            System.out.println("\n-Menu-");
            System.out.println("1. Registrar mascota");
            System.out.println("2. Registrar dispositivo");
            System.out.println("3. Asociar dispositivo");
            System.out.println("4. Registrar ubicacion");
            System.out.println("5. Consultar informacion");
            System.out.println("6. Salir");
            opcion = leerNumero("Seleccione una opcion: ");

            if (opcion == 1) {
                String id = leerTexto("ID mascota: ");
                String nombre = leerTexto("Nombre mascota: ");
                String tipo = leerTexto("Tipo animal: ");
                Mascota mascota = new Mascota(id, nombre, tipo, "ACTIVA", (Dispositivo)null);
                Data.registrarMascota(mascota);
                System.out.println("Mascota registrada");
            } else if (opcion == 2) {
                String codigo = leerTexto("Codigo dispositivo: ");
                Dispositivo dispositivo = new Dispositivo(codigo);
                Data.registrarDispositivo(dispositivo);
                System.out.println("Dispositivo registrado");
            } else if (opcion == 3) {
                String idMascota = leerTexto("ID de la mascota: ");
                String codigoDispositivo = leerTexto("Codigo del dispositivo: ");
                Data.asociarDispositivo(idMascota, codigoDispositivo);
            } else if (opcion == 4) {
                String codigoDispositivo = leerTexto("Codigo del dispositivo: ");
                String idRegistro = leerTexto("ID del registro: ");
                String ubicacion = leerTexto("Informacion de ubicacion: ");
                RegistroUbicacion registro = new RegistroUbicacion(idRegistro, ubicacion);
                Data.registrarUbicacion(codigoDispositivo, registro);
            } else if (opcion == 5) {
                Data.consultarInformacion();
            }
        }

        System.out.println("Programa finalizado");
    }

    public static String leerTexto(String mensaje) throws Exception {
        System.out.print(mensaje);
        return br.readLine();
    }

    public static int leerNumero(String mensaje) throws Exception {
        System.out.print(mensaje);
        return Integer.parseInt(br.readLine());
    }

    static {
        br = new BufferedReader(new InputStreamReader(System.in));
    }
}
