package sistemasopera;

public class Metodos2 {

    public int fcontador(String texto) {

        if (texto == null || texto.isEmpty()) {
            return 0;
        }

        // Divide o texto pelos espaços
        String[] partes = texto.split(" ");

        return partes.length;
    }
}
