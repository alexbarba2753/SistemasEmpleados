public abstract class Empleado {
    private String codigo;
    private String nombre;
    private String apellido;
    private String cargo;

    public Empleado(String codigo, String nombre, String apellido, String cargo) {
        if (codigo == null || codigo.isEmpty())
            throw new IllegalArgumentException("El código está vacio");
        if (nombre == null || nombre.isEmpty())
            throw new IllegalArgumentException("El nombre está vacio");
        if (apellido == null || apellido.isEmpty())
            throw new IllegalArgumentException("El apellido está vacio");
        if (cargo == null || cargo.isEmpty())
            throw new IllegalArgumentException("El cargo está vacio");
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.cargo = cargo;
    }


    public abstract double calcularSueldo();

    @Override
    public String toString() {
        return " \n| CÓDIGO: " + codigo +
                "| NOMBRE: " + nombre +
                "| APELLIDO: " + apellido +
                "| CARGO: " + cargo +
                "| SUELDO: "+calcularSueldo();

    }

    public double getSueldo() {
        return calcularSueldo();
    }
}
