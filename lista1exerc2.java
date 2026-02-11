package sistemasopera;


import java.util.Scanner;

public class lista1exerc2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Metodos2 m = new Metodos2();

        System.out.println("Digite um texto:");
        String texto = scanner.nextLine();

        int quantidade = m.fcontador(texto);

        System.out.println("O texto possui " + quantidade + " partes.");

        scanner.close();
    }
}
