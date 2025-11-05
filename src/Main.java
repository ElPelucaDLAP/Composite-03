public class Main {
    public static void main(String[] args) {
     empleado e1 = new empleado("Martin","Ceo",20.5);
     empleado e2 = new empleado("Sofia","Cto",18.2);
     empleado e3 = new empleado("Sebastian","Tesorera",15.2);
     empleado e4 = new empleado("Roberto","Contador",11.2);
     departamento d1 = new departamento("Administración general");
     departamento d2 = new departamento("Contabilidad");
     d2.anadirComponente(e3);
     d2.anadirComponente(e4);
        d1.anadirComponente(e1);
        d1.anadirComponente(e2);
        d1.anadirComponente(d2);
        d1.mostrar();

    }
}