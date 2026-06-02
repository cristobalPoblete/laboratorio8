import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        SistemaAsistencia sistema = new SistemaAsistencia();

        sistema.agregarFuncionario("12.345.678-9", "Juan Perez");
        sistema.agregarFuncionario("98.765.432-1", "Ana Gomez");

        sistema.marcarIngreso("12.345.678-9", LocalTime.of(8, 15));
        sistema.marcarIngreso("98.765.432-1", LocalTime.of(8, 45));

        sistema.marcarSalida("12.345.678-9", LocalTime.of(17, 0));
        sistema.marcarSalida("98.765.432-1", LocalTime.of(18, 30));

        sistema.generarArchivoIngresos();
        sistema.generarArchivoSalidas();
    }
}

