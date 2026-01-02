import java.util.Scanner;

public class sistemaHotel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int CAPACIDADE_MAXIMA = 10;
        Reserva[] reservas = new Reserva[CAPACIDADE_MAXIMA];

        int quantidadeAtual = 0;
        int opcao = 0;

        do {

            System.out.println("\n=== SISTEMA DO HOTEL ===");
            System.out.println("Escolha uma opção abaixo:");
            System.out.println("1. Nova Reserva");
            System.out.println("2. Listar Reservas");
            System.out.println("3. Buscar por Hóspede");
            System.out.println("4. Ordernar por dias (Decrescente)");
            System.out.println("5. Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    if (quantidadeAtual < CAPACIDADE_MAXIMA) {
                        System.out.println("Nome do Hóspede: ");
                        String nome = scanner.nextLine();

                        System.out.println("Quantidade de dias: ");
                        int dias = scanner.nextInt();

                        reservas[quantidadeAtual] = new Reserva(nome, dias, (quantidadeAtual + 101));
                        quantidadeAtual++;

                        System.out.println("Reserva efetuada com sucesso!");
                    } else {
                        System.out.println("ERRO: Hotel Lotado!");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Lista de Reservas: ---");
                    if (quantidadeAtual == 0) {
                        System.out.println("Nenhuma Reserva encontrada.");
                    } else {
                        for (int i = 0; i < quantidadeAtual; i++) {
                            System.out.println(reservas[i].toString());
                        }
                    }
                    break;

                case 3:
                    System.out.println("Digite o nome do hóspede para buscar na lista:");
                    String busca = scanner.nextLine();
                    boolean encontrado = false;

                    for (int i = 0; i < quantidadeAtual; i++) {
                        if (reservas[i].getNomeHospede().equalsIgnoreCase(busca)){
                            System.out.println("ENCONTRADO: " + reservas[i]);
                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Hóspede não encontrado!");
                    }
                    break;

                case 4:
                    System.out.println("Ordernando por dias (Decrescente)...");
                    for (int i = 0; i < quantidadeAtual - 1; i++) {
                        for (int j = 0; j < quantidadeAtual - 1 - i; j++) {
                            if (reservas[j].getDiasEstadia() < reservas[j + 1].getDiasEstadia()) {
                                Reserva temp = reservas[j];
                                reservas[j] = reservas [j + 1];
                                reservas[j + 1] = temp;
                            }
                        }
                    }
                    System.out.println("Lista ordenada! Use a opção 2 para visualizar.");
                    break;

                case 5:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção invalida! Selecione outra opção:");
            }
        } while (opcao != 5);

        scanner.close();
    }
}
