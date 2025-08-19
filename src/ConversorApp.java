import java.util.Scanner;

public class ConversorApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 7) {
            System.out.println("****************************************");
            System.out.println("Seja bem-vindo/a ao Conversor de Moeda =]");
            System.out.println("****************************************");
            System.out.println("1) Dólar => Peso argentino");
            System.out.println("2) Peso argentino => Dólar");
            System.out.println("3) Dólar => Real brasileiro");
            System.out.println("4) Real brasileiro => Dólar");
            System.out.println("5) Dólar => Peso colombiano");
            System.out.println("6) Peso colombiano => Dólar");
            System.out.println("7) Sair");
            System.out.print("Escolha uma opção válida: ");
            opcao = sc.nextInt();

            if (opcao >= 1 && opcao <= 6) {
                System.out.print("Digite o valor que deseja converter: ");
                double valor = sc.nextDouble();
                double convertido = 0;
                String de = "", para = "";

                try {
                    switch (opcao) {
                        case 1 -> { de = "USD"; para = "ARS"; }
                        case 2 -> { de = "ARS"; para = "USD"; }
                        case 3 -> { de = "USD"; para = "BRL"; }
                        case 4 -> { de = "BRL"; para = "USD"; }
                        case 5 -> { de = "USD"; para = "COP"; }
                        case 6 -> { de = "COP"; para = "USD"; }
                    }

                    convertido = Conversor.converter(de, para, valor);

                    System.out.printf("Valor %.2f [%s] corresponde ao valor final de %.2f [%s]%n",
                            valor, de, convertido, para);

                } catch (Exception e) {
                    System.out.println("Erro na conversão: " + e.getMessage());
                }
            } else if (opcao != 7) {
                System.out.println("Opção inválida! Tente novamente.");
            }
        }
        sc.close();
        System.out.println("Programa encerrado.");
    }
}