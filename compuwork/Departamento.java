package compuwork;

import java.util.ArrayList;
import java.util.List;

public class Departamento {
    private int idDepartamento;
    private String nombre;
    private String encargado;
    private List<Empleado> empleados;

    // Constructor
    public Departamento(int idDepartamento, String nombre, String encargado) {
        this.idDepartamento = idDepartamento;
        this.nombre = nombre;
        this.encargado = encargado;
        this.empleados = new ArrayList<>();
    }

    // Agregar empleado
    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    // Eliminar empleado
    public void eliminarEmpleado(Empleado empleado) {
        empleados.remove(empleado);
    }

    // Listar empleados con todos los datos
    public void listarEmpleados() {
        System.out.println("Empleados del departamento " + nombre + ":");
        for (Empleado e : empleados) {
            System.out.println(e.toString());
        }
    }

    // Getters
    public int getIdDepartamento() { return idDepartamento; }
    public String getNombre() { return nombre; }
    public String getEncargado() { return encargado; }
    public List<Empleado> getEmpleados() {
    return empleados;
    }
}
