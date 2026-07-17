package gtid232oecg;

import java.time.LocalDate;

public class Mantenimiento {
    private String codigo;
    private LocalDate fechaInicio;
    private LocalDate fechaEntrega;
    private Double costo;

    public Mantenimiento(String codigo, LocalDate fechaInicio, LocalDate fechaEntrega, Double costo) {
        this.codigo = codigo;
        this.fechaInicio = fechaInicio;
        this.fechaEntrega = fechaEntrega;
        this.costo = costo;
    }
   
    public String getCodigo() { return codigo; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public Double getCosto() { return costo; }
}