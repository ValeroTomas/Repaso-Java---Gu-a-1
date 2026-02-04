package Model;

public class Empleado {
    private long id;
    private String nombre;
    private String puesto;
    private double salario;

    public Empleado(long id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
    }

    public Empleado() {
    }

    public long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "\nEmpleado: " +
                "\nid: " + id +
                "\nnombre: " + nombre +
                "\npuesto: " + puesto +
                "\nsalario: " + salario +
                "\n";
    }
}
