package com.zxrentcar;

import java.time.LocalDate;

public class Cliente {
    private String nombre;
    private int edad;
    private String cedula;
    private String tarjeta;
    private String vehiculo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    public Cliente(String nombre, int edad, String cedula, String tarjeta, String vehiculo, LocalDate fechaInicio, LocalDate fechaFin) {
        this.nombre = nombre;
        this.edad = edad;
        this.cedula = cedula;
        this.tarjeta = tarjeta;
        this.vehiculo = vehiculo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getCedula() { return cedula; }
    public String getTarjeta() { return tarjeta; }
    public String getVehiculo() { return vehiculo; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
}