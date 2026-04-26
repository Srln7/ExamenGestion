/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
public class Empleado {
private int id;
private String nombre;
private String puesto;
private String dpi;
private double salario;
private String fechaContratacion;
private int idSucursal;


 public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}

public String getNombre() {
    return nombre;
}

public void setNombre(String nombre) {
    this.nombre = nombre;
}

public String getDpi() {
    return dpi;
}

public void setDpi(String dpi) {
    this.dpi = dpi;
}

public String getPuesto() {
    return puesto;
}

public void setPuesto(String puesto) {
    this.puesto = puesto;
}

public double getSalario() {
    return salario;
}

public void setSalario(double salario) {
    this.salario = salario;
}

public String getFechaContratacion() {
    return fechaContratacion;
}

public void setFechaContratacion(String fechaContratacion) {
    this.fechaContratacion = fechaContratacion;
}

public int getIdSucursal() {
    return idSucursal;
}

public void setIdSucursal(int idSucursal) {
    this.idSucursal = idSucursal;
}
}
