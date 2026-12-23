package model;

public class Cliente {
    private int id;
    private String nombre;
    private String correo;
    private String ciudad;

    public Cliente(int id, String nombre, String correo, String ciudad) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.ciudad = ciudad;
    }

    public Cliente(String nombre, String correo, String ciudad) {
        this.nombre = nombre;
        this.correo = correo;
        this.ciudad = ciudad;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getcorreo() { return correo; }
    public String getCiudad() { return ciudad; }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nombre='" + nombre
                + "', correo='" + correo + "', ciudad='" + ciudad + "'}";
    }
}