public class TestReferencias {

    // modificar, se muestra 'Vinilos' porque se cambia el estado interno del objeto al que apunta c1.
    // - reasignar(c1): seguirá mostrando "Vinilos".
    // - incrementar(numero): seguirá mostrando 5.
    // - Caja a = new Caja("Libros"); Caja b = a; al cambiar c ', 'a' también mostrará el nuevo valor
    //   porque ambas variables apuntan al mismo objeto en memoria.
    // - Caja c = null; c.getContenido(); lanzará una NullPointerException.

    public static void main(String[]args){
        Caja c1=new Caja("Libros");
        int numero=5;

        modificar(c1);
        System.out.println(c1.getContenido());

        reasignar(c1);
        System.out.println(c1.getContenido());

        incrementar(numero);
        System.out.println(numero);
    }


    public static void modificar(Caja c){
        c.setContenido("Vinilos");
    }

    public static void reasignar(Caja c){
        c= new Caja("nueva");
    }

    public static void incrementar(int n){
        n=n+10;
    }
}
