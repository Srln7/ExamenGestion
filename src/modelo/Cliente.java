/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
public class Cliente {
private int id;
private String nombre;
private String nit;
private String dpi;
private String telefono;
private String correo;
private String tipoCliente;
private String fechaRegistro;
private String idSucursal;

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

public String getNit() {
    return nit;
}

public void setNit(String nit) {
    this.nit = nit;
}

public String getDpi() {
    return dpi;
}

public void setDpi(String dpi) {
    this.dpi = dpi;
}

public String getTelefono() {
    return telefono;
}

public void setTelefono(String telefono) {
    this.telefono = telefono;
}

public String getCorreo() {
    return correo;
}

public void setCorreo(String correo) {
    this.correo = correo;
}

public String getTipoCliente() {
    return tipoCliente;
}

public void setTipoCliente(String tipoCliente) {
    this.tipoCliente = tipoCliente;
}

public String getFechaRegistro() {
    return fechaRegistro;
}

public void setFechaRegistro(String fechaRegistro) {
    this.fechaRegistro = fechaRegistro;
}

public String getIdSucursal() {
    return idSucursal;
}

public void setIdSucursal(String idSucursal) {
    this.idSucursal = idSucursal;
}  
}
