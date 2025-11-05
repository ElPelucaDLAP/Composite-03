import java.util.ArrayList;

public class departamento implements componente {
    String nombre;
    ArrayList<componente> componentes;
    public departamento (String nombre){
        this.nombre=nombre;
        this.componentes= new ArrayList<>();
    }

    @Override
    public void mostrar() {
        System.out.println("Departamento: "+nombre+" contiene: ");
        for (componente c :componentes){
            c.mostrar();
        }
        System.out.println("El salario total es de: "+darSalario());
    }

    @Override
    public double darSalario() {
        double salarioTotal = 0;
        for (componente c : componentes){
        salarioTotal+=c.darSalario();
        }
        return salarioTotal;
    }

    public void anadirComponente (componente nuevoComponente){
        componentes.add(nuevoComponente);
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<componente> getComponentes() {
        return componentes;
    }

    public void setComponentes(ArrayList<componente> componentes) {
        this.componentes = componentes;
    }
}
