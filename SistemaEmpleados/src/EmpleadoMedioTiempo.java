public class EmpleadoMedioTiempo extends Empleado{
    private int horasTrabajadas;
    private double pagoPorHora;

    public EmpleadoMedioTiempo(String codigo, String nombre, String apellido, String cargo, int horasTrabajadas, double pagoPorHora) {
        super(codigo, nombre, apellido, cargo);
        if (horasTrabajadas < 0)
            throw new IllegalArgumentException("Las horas no pueden ser negativas");
        if (pagoPorHora < 0)
            throw new IllegalArgumentException("El pago por horas no puede ser negativo");
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public double calcularSueldo() {
        return (double) horasTrabajadas * pagoPorHora;
    }
}
