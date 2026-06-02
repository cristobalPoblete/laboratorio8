import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SistemaAsistencia {
    Funcionario[] funcionarios = new Funcionario[100];
    int contadorFuncionarios = 0;

    void agregarFuncionario(String rut, String nombre) {
        funcionarios[contadorFuncionarios] = new Funcionario();
        funcionarios[contadorFuncionarios].asignarDatos(rut, nombre);
        contadorFuncionarios++;
    }

    void marcarIngreso(String rut, LocalTime hora) {
        for (int i = 0; i < contadorFuncionarios; i++) {
            if (funcionarios[i].rut.equals(rut)) {
                funcionarios[i].registrarIngreso(hora);
            }
        }
    }

    void marcarSalida(String rut, LocalTime hora) {
        for (int i = 0; i < contadorFuncionarios; i++) {
            if (funcionarios[i].rut.equals(rut)) {
                funcionarios[i].registrarSalida(hora);
            }
        }
    }

    void generarArchivoIngresos() {
        LocalDate hoy = LocalDate.now();
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd_MM_yyyy");

        String nombreArchivo = "Ingreso Empleados Fecha_" + hoy.format(formatoFecha) + ".txt";

        try (FileWriter fileWriter = new FileWriter(nombreArchivo);
             PrintWriter printWriter = new PrintWriter(fileWriter)) {

            LocalTime limiteIngreso = LocalTime.of(8, 30);
            DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");

            for (int i = 0; i < contadorFuncionarios; i++) {
                if (funcionarios[i].horaIngreso != null) {
                    String linea = "Rut: [" + funcionarios[i].rut + "] | Nombre: [" + funcionarios[i].nombre +
                            "] | Hora de ingreso: [" + funcionarios[i].horaIngreso.format(formatoHora) + "]";

                    if (funcionarios[i].horaIngreso.isAfter(limiteIngreso)) {
                        linea += " | ATRASO";
                    }
                    printWriter.println(linea);
                }
            }
            printWriter.close();
            System.out.println("Archivo de ingresos generado exitosamente.");
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo de ingresos: " + e.getMessage());
        }
    }

    void generarArchivoSalidas() {
        LocalDate hoy = LocalDate.now();
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd_MM_yyyy");
        String nombreArchivo = "Salida_Empleados_Fecha_" + hoy.format(formatoFecha) + ".txt";

        try (FileWriter fileWriter = new FileWriter(nombreArchivo);
             PrintWriter printWriter = new PrintWriter(fileWriter)) {

            LocalTime limiteSalida = LocalTime.of(17, 0);
            DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");

            for (int i = 0; i < contadorFuncionarios; i++) {
                if (funcionarios[i].horaSalida != null) {
                    String linea = "Rut: [" + funcionarios[i].rut + "] | Nombre: [" + funcionarios[i].nombre +
                            "] | Hora de salida: [" + funcionarios[i].horaSalida.format(formatoHora) + "]";

                    if (funcionarios[i].horaSalida.isAfter(limiteSalida)) {
                        Duration extra = Duration.between(limiteSalida, funcionarios[i].horaSalida);
                        long horasExtra = extra.toHours();
                        long minutosExtra = extra.toMinutesPart();
                        linea += " | TIEMPO EXTRA: " + horasExtra + "h " + minutosExtra + "m";
                    }
                    printWriter.println(linea);
                }
            }
            printWriter.close();
            System.out.println("Archivo de salidas generado exitosamente.");
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo de salidas: " + e.getMessage());
        }
    }
}
