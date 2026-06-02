import java.io.BufferedReader;
import java.io.FileReader;
import java.time.Duration;
import java.time.LocalTime;

public class Empleado {

    public static void main(String[] args) {

        String archivoIngreso = "Ingreso.txt";
        String archivoSalida = "Salida.txt";

        try {

            System.out.println("REGISTROS DE INGRESO");

            BufferedReader lectorIngreso = new BufferedReader(new FileReader(archivoIngreso));

            String linea;

            while ((linea = lectorIngreso.readLine()) != null) {

                String horaTexto = linea.substring(linea.lastIndexOf("[") + 1, linea.lastIndexOf("]"));

                LocalTime horaIngreso = LocalTime.parse(horaTexto);

                if (horaIngreso.isAfter(LocalTime.of(8, 30))) {
                    linea = linea + " [ATRASO]";
                }

                System.out.println(linea);
            }

            lectorIngreso.close();

            System.out.println("\nREGISTROS DE SALIDA");

            BufferedReader lectorSalida = new BufferedReader(new FileReader(archivoSalida));

            while ((linea = lectorSalida.readLine()) != null) {

                String horaTexto = linea.substring(linea.lastIndexOf("[") + 1, linea.lastIndexOf("]"));

                LocalTime horaSalida = LocalTime.parse(horaTexto);

                if (horaSalida.isAfter(LocalTime.of(17, 0))) {

                    Duration tiempoExtra = Duration.between(LocalTime.of(17, 0), horaSalida);

                    long horas = tiempoExtra.toHours();
                    long minutos = tiempoExtra.toMinutes() % 60;

                    linea = linea + " [TIEMPO EXTRA: " + horas + "h " + minutos + "m]";
                }

                System.out.println(linea);
            }

            lectorSalida.close();

        } catch (Exception e) {

            System.out.println("Ocurrió un error:");
            e.printStackTrace();
        }
    }
}
