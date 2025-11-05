public class empleado implements  componente{
    String nombre;
    String puesto;
    double salario;
    public empleado (String nombre, String puesto,double salario){
        this.nombre=nombre;
        this.puesto=puesto;
        this.salario=salario;
    }

    @Override
    public void mostrar() {
        System.out.println("Empleado: "+this.nombre+" puesto: "+this.puesto+" salario: "+this.salario);
    }

    @Override
    public double darSalario() {
        return this.salario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }
}
