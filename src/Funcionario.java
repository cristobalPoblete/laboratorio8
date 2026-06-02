import java.time.LocalTime;

public class Funcionario {
    String rut;
    String nombre;
    LocalTime horaIngreso;
    LocalTime horaSalida;

    void asignarDatos(String r, String n) {
        rut = r;
        nombre = n;
    }

    void registrarIngreso(LocalTime hora) {
        horaIngreso = hora;
    }

    void registrarSalida(LocalTime hora) {
        horaSalida = hora;
    }
}