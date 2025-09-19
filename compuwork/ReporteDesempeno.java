package compuwork;


import java.util.Date;


public class ReporteDesempeno {
    private int idReporte;
    private String tipo; // Ejemplo: "Anual", "Mensual"
    private Date fecha;
    private String observaciones;

    // Constructor
    public ReporteDesempeno(int idReporte, String tipo, Date fecha, String observaciones) {
        this.idReporte = idReporte;
        this.tipo = tipo;
        this.fecha = fecha;
        this.observaciones = observaciones;
    }

    // Generar reporte para un empleado
    public void generarParaEmpleado(Empleado empleado) {
        System.out.println("Generando reporte de desempeño para: " + empleado.getNombre());
        System.out.println(" - Documento: " + empleado.getDocumento());
        System.out.println(" - Estado: " + empleado.getEstado());
        System.out.println(" - Antigüedad: " + empleado.calcularAntiguedad() + " años");
        System.out.println(" - Salario Base: " + empleado.getSalarioBase());
        System.out.println(" - Observaciones: " + observaciones);
        System.out.println("-----------------------------------");
        
    }

    // Generar reporte para todo un departamento
    public void generarParaDepartamento(Departamento departamento) {
        System.out.println("Generando reporte de desempeño para el departamento: " + departamento.getNombre());
        for (Empleado e : departamento.getEmpleados()) 
           generarParaEmpleado(e); }
}
