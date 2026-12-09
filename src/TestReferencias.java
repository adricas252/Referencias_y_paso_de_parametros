public class TestReferencias {

    public static void modificar(Caja c, String nuevoContenido) {
        c.setContenido(nuevoContenido);
    }

    public static void reasignar(Caja c) {
        c = new Caja("nueva");
    }

    public static void incrementar(int n) {
        n = n + 10;
    }

    public static void main(String[] args) {
        Caja caja = new Caja("inicial");
        int numero = 5;

        System.out.println("Estado inicial -> caja: " + caja.getContenido() + ", numero: " + numero);

        modificar(caja, "juegos");
        System.out.println("Después de modificar -> caja: " + caja.getContenido() + ", numero: " + numero);

        reasignar(caja);
        System.out.println("Después de reasignar -> caja: " + caja.getContenido() + ", numero: " + numero);

        incrementar(numero);
        System.out.println("Después de incrementar -> caja: " + caja.getContenido() + ", numero: " + numero);

        Caja a = new Caja("libros");
        Caja b = a;
        b.setContenido("comics");
        System.out.println("Contenido de 'a' tras modificar 'b': " + a.getContenido());

        Caja c = null;
        try {
            System.out.println(c.getContenido());
        } catch (NullPointerException e) {
            System.out.println("Excepción en c.getContenido() con c = null: " + e);
        }
    }
}
