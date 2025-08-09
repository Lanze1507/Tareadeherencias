public class Alumno {
    private String nombre;
    private String apellido;
    private int edad;
    private String carne;

    public Alumno(String carne) {
        this.carne = carne;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getCarne() { return carne; }
    public void setCarne(String carne) { this.carne = carne; }
    @Override
    public String toString() {
        return "Alumno{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", edad=" + edad +
                ", carne='" + carne + '\'' +
                '}';
    }
}

