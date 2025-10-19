public class Somatoriasnotas {
    public static void main(String args[]) {

        calculoMediaNotas();
    }

    public static void calculoMediaNotas() {
        System.out.println("***** Calculo da Média de 4 Notas *****");

        int nota1 = 7;
        int nota2 = 8;
        int nota3 = 6;
        int nota4 = 9;

        int soma = nota1 + nota2 + nota3 + nota4;
        double media = soma / 4.0;

        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Nota 3: " + nota3);
        System.out.println("Nota 4: " + nota4);
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + media);
    }
}
