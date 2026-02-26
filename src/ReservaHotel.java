import com.sistemadereservasdehotel.entitys.Hospedes;
import java.util.Scanner;

public class ReservaHotel {

    // Variáveis globais para serem usadas em todos os métodos
    static int contagemHospedes = 0;
    static Scanner scanner = new Scanner(System.in);
    static Hospedes[] hospedesLista = new Hospedes[100];

    public static void main(String[] args) {
        int escolha;

        // Repete o menu até o usuário escolher a opção 5
        do {
            System.out.println("\n-----Menu-----");
            System.out.println("1 - Cadastrar Novos hóspedes");
            System.out.println("2 - Listar Hóspedes");
            System.out.println("3 - Buscar Reservas por nome do hóspedes");
            System.out.println("4 - Ordenar Reservas por numeros de dias (ordem decrescente)");
            System.out.println("5 - Sair");
            System.out.println("--------------");
            System.out.println("Digite o numero de qual opçao deseja selecionar");

            escolha = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer do scanner

            // Chama o método correspondente à opção escolhida
            switch (escolha) {
                case 1 -> cadastrarReserva();
                case 2 -> listarHospedes();
                case 3 -> buscarReserva();
                case 4 -> ordenarReservas();
                case 5 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        } while (escolha != 5);
    }


    // Método para cadastrar uma nova reserva
    public static void cadastrarReserva() {

        // Verifica se a lista de hóspedes já está cheia
        if (contagemHospedes >= hospedesLista.length) {
            System.out.println("Capacidade máxima do hotel atingida!");
            return;
        }

        System.out.println("Cadastrar Novos hóspedes");

        System.out.println("DIGITE O NOME DO NOVO HOSPEDE");
        String NomeHospede = scanner.nextLine();

        // Pede o tipo de quarto e repete até o usuário digitar uma opção válida
        System.out.println("DIGITE O TIPO DE QUARTO EX: STANDARD // LUXO // PRESIDENCIAL");
        String TipoQuarto = scanner.nextLine().toUpperCase();
        while (!TipoQuarto.equals("STANDARD") && !TipoQuarto.equals("LUXO") && !TipoQuarto.equals("PRESIDENCIAL")) {
            System.out.println("Por favor Digite o tipo de quarto corretamente.");
            System.out.println("DIGITE O TIPO DE QUARTO EX: STANDARD // LUXO // PRESIDENCIAL");
            TipoQuarto = scanner.nextLine().toUpperCase();
        }

        // Pede os dias de estadia e não aceita números negativos ou zero
        System.out.println("DIGITE O NUMEROS DE DIAS DE ESTADIA");
        int NumEstadia = scanner.nextInt();
        while (NumEstadia <= 0) {
            System.out.println("Por favor coloque um numero maior que 0");
            System.out.println("DIGITE O NUMEROS DE DIAS DE ESTADIA");
            NumEstadia = scanner.nextInt();
        }

        // Pede o valor da diária e não aceita números negativos ou zero
        System.out.println("DIGITE O VALOR DA DIÁRIA");
        double ValorDiaria = scanner.nextDouble();
        while (ValorDiaria <= 0) {
            System.out.println("Por favor coloque um valor maior que 0");
            System.out.println("DIGITE O VALOR DA DIÁRIA");
            ValorDiaria = scanner.nextDouble();
        }
        scanner.nextLine(); // Limpa o buffer do scanner

        // Cria o objeto passando todas as variáveis e salva na lista
        Hospedes NovoHospede = new Hospedes(NomeHospede, TipoQuarto, NumEstadia, ValorDiaria);
        hospedesLista[contagemHospedes] = NovoHospede;
        contagemHospedes++;

        System.out.println("Hóspede Cadastrado.");
    }

    // Método para listar todos os hóspedes cadastrados
    public static void listarHospedes() {
        System.out.println("\nListar Hóspedes");
        System.out.println("LISTA DE TODOS OS HÓSPEDES ATUAIS");
        System.out.println("---------------------------------");

        // Verifica se tem alguém na lista
        if (contagemHospedes == 0) {
            System.out.println("Nenhum hóspede cadastrado.");
            return;
        }

        // Percorre a lista e imprime os dados de cada hóspede
        for (int i = 0; i < contagemHospedes; i++) {
            System.out.println(hospedesLista[i].toString());
            System.out.println("---------------------------------");
        }
    }

    // Método para buscar um hóspede digitando o nome
    public static void buscarReserva() {
        System.out.println("\nBuscar Reservas por nome do hóspedes");
        System.out.println("Digite qual nome deseja procurar");
        String procuraDeNome = scanner.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < contagemHospedes; i++) {
            // Verifica se o nome digitado faz parte do nome salvo na lista
            if (hospedesLista[i].getNome().toLowerCase().contains(procuraDeNome.toLowerCase())) {
                System.out.println("Nome encontrado:");
                System.out.println(hospedesLista[i].toString());
                System.out.println("---------------------------------");
                encontrado = true;
            }
        }

        // Se terminar o loop e não achar ninguém, avisa o usuário
        if (!encontrado) {
            System.out.println("Hospede não encontrado");
        }
    }
    // Método para ordenar as reservas da maior quantidade de dias para a menor

    public static void ordenarReservas() {
        System.out.println("\nVejas as reservas em ordem");

        for (int i = 0; i < contagemHospedes - 1; i++) {
            for (int j = 0; j < contagemHospedes - 1 - i; j++) {

                // Compara se o atual tem menos dias que o próximo
                if (hospedesLista[j].getDiasDeEstadia() < hospedesLista[j + 1].getDiasDeEstadia()) {

                    // Se tiver, troca os dois de posição na lista
                    Hospedes aux = hospedesLista[j];
                    hospedesLista[j] = hospedesLista[j + 1];
                    hospedesLista[j + 1] = aux;
                }
            }
        }
        System.out.println("Lista ordenada com sucesso! Acesse a Opção 2 para ver.");
    }
}