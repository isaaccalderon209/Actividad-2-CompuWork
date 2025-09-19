package compuwork;

import java.util.Date;


public class Empleado {
    private int idEmpleado;
    private String nombre;
    private String documento;
    private String email;
    private Date fechaIngreso;
    private double salarioBase;
    private String estado;

    // Constructor
    public Empleado(int idEmpleado, String nombre, String documento, String email, Date fechaIngreso, double salarioBase, String estado) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.documento = documento;
        this.email = email;
        this.fechaIngreso = fechaIngreso;
        this.salarioBase = salarioBase;
        this.estado = estado;
    }

    // Método simple: calcular antigüedad (años)
    public int calcularAntiguedad() {
        long diferencia = new Date().getTime() - fechaIngreso.getTime();
        long anios = diferencia / (1000L * 60 * 60 * 24 * 365);
        return (int) anios;
    }

    // Getters
    public int getIdEmpleado() { return idEmpleado; }
    public String getNombre() { return nombre; }
    public String getDocumento() { return documento; }
    public String getEmail() { return email; }
    public Date getFechaIngreso() { return fechaIngreso; }
    public double getSalarioBase() { return salarioBase; }
    public String getEstado() { return estado; }

    // Mostrar todos los datos del empleado
    @Override
    public String toString() {
    return "Empleado{" +
            "ID=" + idEmpleado +
            ", Nombre='" + nombre + '\'' +
            ", Documento='" + documento + '\'' +
            ", Email='" + email + '\'' +
            ", Fecha de Ingreso=" + fechaIngreso +
            ", Salario Base=" + salarioBase +
            ", Estado='" + estado + '\'' +
            ", Antigüedad=" + calcularAntiguedad() + " años" +
            "}";
    }
}

