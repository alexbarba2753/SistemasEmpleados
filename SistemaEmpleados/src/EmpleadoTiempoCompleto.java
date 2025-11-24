public class EmpleadoTiempoCompleto extends Empleado {
    private double sueldoBase;
    private double bonoEspecial;

    public EmpleadoTiempoCompleto(String codigo, String nombre, String apellido, String cargo, double sueldoBase, double bonoEspecial) {
        super(codigo, nombre, apellido, cargo);
        if (sueldoBase < 0)
            throw new IllegalArgumentException("El Sueldo no puede ser negativo");
        if (bonoEspecial < 0)
            throw new IllegalArgumentException("El Bono Especial no puede ser negativo");
        this.sueldoBase = sueldoBase;
        this.bonoEspecial = bonoEspecial;
    }


    @Override
    public double calcularSueldo() {
        return sueldoBase + bonoEspecial;
    }
}
