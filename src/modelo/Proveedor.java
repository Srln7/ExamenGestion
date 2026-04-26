/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
public class Proveedor {
private int id;
private String nombreEmpresa;
private String nit;
private String contacto;
private String productoPrincipal;
private String telefono;
private int idSucursal;
private String fechaContrato;

public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}

public String getNombreEmpresa() {
    return nombreEmpresa;
}

public void setNombreEmpresa(String nombreEmpresa) {
    this.nombreEmpresa = nombreEmpresa;
}

public String getNit() {
    return nit;
}

public void setNit(String nit) {
    this.nit = nit;
}

public String getContacto() {
    return contacto;
}

public void setContacto(String contacto) {
    this.contacto = contacto;
}

public String getTelefono() {
    return telefono;
}

public void setTelefono(String telefono) {
    this.telefono = telefono;
}

public String getProductoPrincipal() {
    return productoPrincipal;
}

public void setProductoPrincipal(String productoPrincipal) {
    this.productoPrincipal = productoPrincipal;
}

public String getFechaContrato() {
    return fechaContrato;
}

public void setFechaContrato(String fechaContrato) {
    this.fechaContrato = fechaContrato;
}

public int getIdSucursal() {
    return idSucursal;
}

public void setIdSucursal(int idSucursal) {
    this.idSucursal = idSucursal;
}
}
