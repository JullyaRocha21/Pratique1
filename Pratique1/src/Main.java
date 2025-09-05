import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GerenciadorEventos gerenciador = new GerenciadorEventos();

        System.out.println("=== CADASTRO DE USUÁRIO ===");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Cidade: ");
        String cidade = sc.nextLine();

        Usuario usuario = new Usuario(nome, email, cidade);

        int opcao;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar evento");
            System.out.println("2 - Listar eventos");
            System.out.println("3 - Participar de evento");
            System.out.println("4 - Meus eventos confirmados");
            System.out.println("5 - Cancelar participação");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 
            
            switch (opcao) {
             case 1:
             System.out.print("Nome do evento: ");
             String nomeEvento = sc.nextLine();
             System.out.print("Endereço: ");
             String endereco = sc.nextLine();
             System.out.print("Categoria: ");
             String categoria = sc.nextLine();
             System.out.print("Data e Hora (dd/MM/yyyy HH:mm): ");
             String dataHora = sc.nextLine();
             LocalDateTime horario = LocalDateTime.parse(dataHora, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
             System.out.print("Descrição: ");
             String descricao = sc.nextLine();

             Evento evento = new Evento(nomeEvento, endereco, categoria, horario, descricao);
             gerenciador.cadastrarEvento(evento);
             System.out.println("Evento cadastrado com sucesso!");
             break;

             case 2:
             gerenciador.listarEventos();
             break;

             case 3:
             gerenciador.listarEventos();
             System.out.print("Digite o número do evento para participar: ");
             int indicePart = sc.nextInt() - 1;
             Evento evPart = gerenciador.getEvento(indicePart);
             if (evPart != null) {
             usuario.confirmarEvento(evPart);
             System.out.println("Confirmação realizada!");
             } else {
             System.out.println("Evento inválido.");
             }
             break;

             case 4:
             List<Evento> confirmados = usuario.getEventosConfirmados();
             if (confirmados.isEmpty()) {
             System.out.println("Nenhum evento confirmado.");
             } else {
             confirmados.forEach(System.out::println);
             }
             break;

             case 5:
             List<Evento> eventosUser = usuario.getEventosConfirmados();
             if (eventosUser.isEmpty()) {
             System.out.println("Nenhum evento confirmado para cancelar.");
             } else {
             for (int i = 0; i < eventosUser.size(); i++) {
             System.out.println((i + 1) + " - " + eventosUser.get(i));
             }
             System.out.print("Escolha o evento para cancelar: ");
             int indiceCancel = sc.nextInt() - 1;
             if (indiceCancel >= 0 && indiceCancel < eventosUser.size()) {
             usuario.cancelarEvento(eventosUser.get(indiceCancel));
             System.out.println("Participação cancelada.");
             } else {
             System.out.println("Opção inválida.");
             }
             }
             break;

             case 0:
             System.out.println("Saindo do sistema...");
             break;

             default:
             System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}
