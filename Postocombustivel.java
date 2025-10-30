import java.util.Scanner;

public class Postocombustivel {
    public static void main(String[] args) { // Correção: Assinatura correta do método main
        Scanner input = new Scanner(System.in);

        // Preços por litro
        // Correção: Variáveis de preço devem ser double e final (constantes)
        final double PRECO_ALCOOL = 1.90;
        final double PRECO_GASOLINA = 2.50;
        double desconto = 0.0;
        double valorSemDesconto;
        double valorComDesconto;
        double precoLitro; // Variável para armazenar o preço do combustível escolhido

        // Entradas
        // Correção: System.out.println (faltava o .out)
        System.out.println("=== POSTO DE COMBUSTIVEL ===");
        System.out.print("Informe o tipo de combustivel (A-Álcool, G-Gasolina): ");

        // Correção: Sintaxe do método: .nextLine().trim().toUpperCase()
        String tipo = input.nextLine().trim().toUpperCase();

        System.out.print("Informe a quantidade de litros vendidos: ");
        double litros = input.nextDouble();

        // Estrutura de Decisão
        if (tipo.equals("A")) {
            // Álcool
            precoLitro = PRECO_ALCOOL;
            
            // Lógica de Desconto para Álcool
            if (litros <= 20) {
                desconto = 0.03; // 3%
            } else {
                desconto = 0.05; // 5%
            }

            valorSemDesconto = litros * precoLitro;
            valorComDesconto = valorSemDesconto - (valorSemDesconto * desconto);

            // Exibição (Álcool)
            System.out.println("\n=== NOTA DE COMPRA ===");
            System.out.printf("Combustivel: Álcool%n");
            System.out.printf("Quantidade: %.2f litros%n", litros);
            System.out.printf("Preço por litro: R$ %.2f%n", precoLitro);
            System.out.printf("Desconto aplicado: %.0f%%%n", desconto * 100);
            System.out.printf("Valor total a pagar: R$ %.2f%n", valorComDesconto);

        } else if (tipo.equals("G")) {
            // Gasolina
            precoLitro = PRECO_GASOLINA;
            
            // Lógica de Desconto para Gasolina
            if (litros <= 20) {
                desconto = 0.04; // 4%
            } else { // Correção: 'else' simples para a condição litros > 20
                desconto = 0.06; // 6%
            }

            valorSemDesconto = litros * precoLitro;
            valorComDesconto = valorSemDesconto - (valorSemDesconto * desconto);
            
            // Exibição (Gasolina)
            System.out.println("\n=== NOTA DE COMPRA ===");
            System.out.printf("Combustivel: Gasolina%n");
            System.out.printf("Quantidade: %.2f litros%n", litros);
            System.out.printf("Preço por litro: R$ %.2f%n", precoLitro);
            System.out.printf("Desconto aplicado: %.0f%%%n", desconto * 100);
            System.out.printf("Valor total a pagar: R$ %.2f%n", valorComDesconto);

        } else {
            // Caso o tipo seja inválido
            // Correção: Sintaxe correta para System.out.println()
            System.out.println("Tipo de combustivel inválido! Use 'A' para Álcool ou 'G' para Gasolina.");
        }

        input.close();
    }
}