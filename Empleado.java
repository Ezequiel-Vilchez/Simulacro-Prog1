public class Empleado {
    private String nombre;
    private double sueldo;

    public Empleado(String nombre, double sueldo) {
        this.nombre = nombre;
        this.sueldo = sueldo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSueldo() {
        return this.sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public void mostrarDatos() {
        System.out.println("Empleado " + this.nombre + " -Sueldo: $" + this.sueldo);
    }

    public Empleado buscarPorNombre(Empleado[] empleados, String nombreBuscado) {
        if (empleados == null || nombreBuscado == null) {
            return null;
        }
        for (int i = 0; i < empleados.length; i++) {
            Empleado e = empleados[i];
            if (e != null && e.toString().contains(nombreBuscado)) {
                return e;
            }
        }
        return null;
    }
}