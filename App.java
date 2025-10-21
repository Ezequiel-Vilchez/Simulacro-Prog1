public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Empleado e1 = new Empleado("Roberto", 100000.0);
        Empleado e2 = new Empleado("Juan", 200000.0);
        Empleado e3 = new Empleado("Esteban", 10000.0);

        e1.mostrarDatos();
        e2.mostrarDatos();

        Gerente g1 = new Gerente("Faustino", 1000000.0, "Ingenieria");

        g1.mostrarDatos();

        Desarrollador d1 = new Desarrollador("Ezequiel", 5000000.0, "Java");

        d1.mostrarDatos();

        System.out.println("-----------------------------------------------------------------");

        Empresa miEmpresa = new Empresa();

        miEmpresa.mostrarInformacion(e1);
        miEmpresa.mostrarInformacion(e2);
        miEmpresa.mostrarInformacion(g1);
        miEmpresa.mostrarInformacion(d1);

        System.out.println("-----------------------------------------------------------------");

        Empleado[] miArregloDeEmpleados = { e1, e2, e3 };
        Empresa miEmpresa1 = new Empresa();

        //  Llamamos al método para ordenar
        miEmpresa1.ordenarPorSueldo(miArregloDeEmpleados);

        //  Mostramos el arreglo DESPUÉS de ordenar
        System.out.println("\n--- ORDENADO POR SUELDO (Mayor a Menor) ---");


        for (int i = 0; i < miArregloDeEmpleados.length; i++) {
            Empleado emp = miArregloDeEmpleados[i];
            emp.mostrarDatos();
        }

        System.out.println("--------------------------------------------------------------------");

        //  PREPARA LA BÚSQUEDA
        String nombreBuscado = "Esteban";

        //  LLAMA AL MÉTODO Y GUARDA EL RESULTADO
        Empleado empleadoEncontrado = miEmpresa1.buscarPorNombre(miArregloDeEmpleados, nombreBuscado);

        if (empleadoEncontrado != null) {
            System.out.println("Resultado para '" + nombreBuscado + "': ¡ENCONTRADO!");

            empleadoEncontrado.mostrarDatos();

        } else {
            System.out.println("Resultado para '" + nombreBuscado + "': NO ENCONTRADO.");
        }
    }
}
