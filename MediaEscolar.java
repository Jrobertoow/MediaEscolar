import java.util.Scanner;

public class MediaEscolar {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String nome;
        double nota1, nota2, nota3, media;

        System.out.print("Digite o nome do aluno: ");
        nome = entrada.nextLine();

        System.out.print("Digite a Nota 1: ");
        nota1 = entrada.nextDouble();

        System.out.print("Digite a Nota 2: ");
        nota2 = entrada.nextDouble();

        System.out.print("Digite a Nota 3: ");
        nota3 = entrada.nextDouble();

        media = (nota1 + nota2 + nota3) / 3;

        System.out.println("\nAluno: " + nome);
        System.out.printf("Média: %.2f\n", media);

        if (media >= 7) {
            System.out.println("Situação: Aprovado");
        } else if (media >= 5) {
            System.out.println("Situação: Recuperação");
        } else {
            System.out.println("Situação: Reprovado");
        }

        entrada.close();
    }
}