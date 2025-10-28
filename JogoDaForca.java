import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class JogoDaForca {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String palavraSecreta = "banana";
        StringBuilder palavraOculta = new StringBuilder("_".repeat(palavraSecreta.length()));
        int tentativasRestantes = 6;
        Set<Character> letrasTentadas = new HashSet<>();

        while (tentativasRestantes > 0 && palavraOculta.toString().contains("_")) {
            System.out.println("\nPalavra: " + palavraOculta);
            System.out.println("Tentativas restantes: " + tentativasRestantes);
            System.out.println("Letras já tentadas: " + letrasTentadas);
            System.out.print("Digite uma letra: ");
            char letra = scanner.nextLine().toLowerCase().charAt(0);

            if (letrasTentadas.contains(letra)) {
                System.out.println("Você já tentou essa letra!");
                continue;
            }

            letrasTentadas.add(letra);
            boolean acertou = false;

            for (int i = 0; i < palavraSecreta.length(); i++) {
                if (palavraSecreta.charAt(i) == letra && palavraOculta.charAt(i) == '_') {
                    palavraOculta.setCharAt(i, letra);
                    acertou = true;
                }
            }

            if (!acertou) {
                tentativasRestantes--;
                System.out.println("Letra incorreta!");
            }
        }

        if (palavraOculta.toString().equals(palavraSecreta)) {
            System.out.println("\n🎉 Parabéns! Você acertou: " + palavraSecreta);
        } else {
            System.out.println("\n😢 Você perdeu! A palavra era: " + palavraSecreta);
        }

        scanner.close();
    }
}