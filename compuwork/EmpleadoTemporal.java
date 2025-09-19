package compuwork;


import java.util.Date;

public class EmpleadoTemporal extends Empleado {
    private Date fechaFinContrato; // Fin de contrato

    public EmpleadoTemporal(int idEmpleado, String nombre, String documento, String email,
                            Date fechaIngreso, double salarioBase, String estado, Date fechaFinContrato) {
        super(idEmpleado, nombre, documento, email, fechaIngreso, salarioBase, estado);
        this.fechaFinContrato = fechaFinContrato;
    }

    public Date getFechaFinContrato() { return fechaFinContrato; }
    public void setFechaFinContrato(Date fechaFinContrato) { this.fechaFinContrato = fechaFinContrato; }

    @Override
    public String toString() {
        return super.toString() + ", Tipo=Temporal, FinContrato=" + fechaFinContrato;
    }
}
