package compuwork;

import java.util.Date;

public class CompuWork {
    public static void main(String[] args) {
        try {
            // Crear empleados de diferentes tipos
            Empleado e1 = new EmpleadoPermanente(
                    1, "Juan Perez", "123456", "juan@email.com",
                    new Date(120, 0, 15), 2500.0, "Activo", 500.0 // Bono = 500
            );

            Empleado e2 = new EmpleadoTemporal(
                    2, "Maria Lopez", "789012", "maria@email.com",
                    new Date(118, 5, 10), 3000.0, "Activo", new Date(125, 5, 30) // Fin contrato 30 junio 2025
            );

            // Crear departamento
            Departamento d1 = new Departamento(101, "Recursos Humanos", "Encargado del personal");
            d1.agregarEmpleado(e1);
            d1.agregarEmpleado(e2);

            // Listar empleados con todos los datos
            d1.listarEmpleados();

            // Crear reporte
            ReporteDesempeno r1 = new ReporteDesempeno(1, "Anual", new Date(), "Buen desempeño general");
            r1.generarParaEmpleado(e1);
            r1.generarParaEmpleado(e2);
            r1.generarParaDepartamento(d1);

        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
