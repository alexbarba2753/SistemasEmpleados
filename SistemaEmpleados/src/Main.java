import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Empresa empresa = new Empresa();

        //Lista Vacia
        System.out.println("==== PRUEBA INGRESO CON UN PARÁMETRO VACIO ====");
        try{
            empresa.registrarEmpleado(new EmpleadoTiempoCompleto("101","","Chango","Analista",800,150));
        }catch (IllegalArgumentException e){
            System.out.println("No ha ingresado algún parámetro: "+e.getMessage());
        }

        try{
            empresa.registrarEmpleado(new EmpleadoTiempoCompleto("101","Shekina","Chango","Analista",-800,150));
        }catch (IllegalArgumentException e){
            System.out.println("El Sueldo no puede ser Negativo: "+e.getMessage());
        }

        int opcion = 0;

        while (opcion != 5) {
            System.out.println("\n==== MENÚ DE EMPLEADOS ====");
            System.out.println("(LOS DATOS YA ESTÁN SETEADOS CON LOS QUE SE DIERON EN LAS INSTRUCCIONES)");
            System.out.println("1. Registrar empleado tiempo completo");
            System.out.println("2. Registrar empleado medio tiempo");
            System.out.println("3. Mostrar empleados registrados");
            System.out.println("4. Mostrar Estadísticas.");
            System.out.println("5. Salir");
            System.out.print("Ingrese una Opción: ");
            opcion = entrada.nextInt();

            try {
                if (opcion < 1 || opcion > 5) {
                    throw new IllegalArgumentException();
                } else if (opcion == 1) {
                    empresa.registrarEmpleado(new EmpleadoTiempoCompleto("101", "Shekina", "Chango", "Analista", 800, 150));
                } else if (opcion == 2) {
                    empresa.registrarEmpleado(new EmpleadoMedioTiempo("102", "Carlos", "Rojas", "Asistente", 40, 5));
                } else if (opcion == 3) {
                    System.out.println("\n==== DATOS =====");
                    System.out.println(empresa.toString());
                } else if (opcion == 4) {
                    try {
                        System.out.println(empresa.empleadoConMayorSueldo());
                    } catch (IndexOutOfBoundsException e){
                        System.out.println("Error: "+e.getMessage());
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Opción inválida");
            }
        }



;








    }
}