import java.util.ArrayList;

public class Empresa {
    private ArrayList<Empleado> empleado;

    public Empresa() {
        this.empleado = new ArrayList<>();
    }


    public void registrarEmpleado(Empleado e){
        if (e == null)
            throw new IllegalArgumentException("No se puede registrar un empleado null");
        empleado.add(e);
    }

    public Empleado empleadoConMayorSueldo(){

        Empleado emp = empleado.get(0);
        return emp;

    }

    @Override
    public String toString() {
        return empleado.toString();
    }
}
