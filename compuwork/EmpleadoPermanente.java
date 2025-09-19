package compuwork;


import java.util.Date;

public class EmpleadoPermanente extends Empleado {
    private double bono; // Ejemplo: bono anual o extra

    public EmpleadoPermanente(int idEmpleado, String nombre, String documento, String email,
                              Date fechaIngreso, double salarioBase, String estado, double bono) {
        super(idEmpleado, nombre, documento, email, fechaIngreso, salarioBase, estado);
        this.bono = bono;
    }

    public double getBono() { return bono; }
    public void setBono(double bono) { this.bono = bono; }

    @Override
    public String toString() {
        return super.toString() + ", Tipo=Permanente, Bono=" + bono;
    }
}
