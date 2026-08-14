import Cinema.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        Filme filme1 = new Filme("Homen aranha 3 ", 120);
        Filme filme2 = new Filme("O Senhor dos Anéis", 180);

        Sala sala1 = new Sala(1, 150);
        Sala sala2 = new Sala(2, 100);


        List<Sessao> sessoesDisponiveis = new ArrayList<>();


        sessoesDisponiveis.add(new Sessao(filme1, sala1, LocalDateTime.of(2026, 8, 15, 14, 0), false));
        sessoesDisponiveis.add(new Sessao(filme1, sala1, LocalDateTime.of(2026, 8, 15, 19, 30), false));
        sessoesDisponiveis.add(new Sessao(filme2, sala2, LocalDateTime.of(2026, 8, 15, 21, 0), false));


        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        Cliente cliente = new Cliente("Luciano", "123.456.789-00");
        Funcionario funcionario = new Funcionario("Carlos", "MAT-9982");

        System.out.println("=== BEM-VINDO AO CINEMA ===");
        System.out.println("Olá, " + cliente.getNome() + "! Veja as sessões disponíveis:\n");


        for (int i = 0; i < sessoesDisponiveis.size(); i++) {
            Sessao s = sessoesDisponiveis.get(i);

            System.out.println("[" + (i + 1) + "] Filme: " + s.getFilme().getTitulo() +
                    " | Sala: " + s.getSala().getNumero() +
                    " | Horário: " + s.getHorario().format(formatador));
        }

        System.out.println("---------------------------");
        System.out.print("Digite o número da sessão que você deseja (1 a 3): ");
        int escolhaSessao = leitor.nextInt();

        leitor.nextLine();

        Sessao sessaoEscolhida = sessoesDisponiveis.get(escolhaSessao - 1);

        System.out.print("Qual tipo de ingresso você deseja? (Digite 'Meia' ou 'Inteira'): ");
        String opcaoEscolhida = leitor.nextLine();

        System.out.println("\nProcessando compra...");


        if (!sessaoEscolhida.isEncerrada()) {
            Ingresso ingresso = new Ingresso(opcaoEscolhida, sessaoEscolhida, cliente, funcionario);

            System.out.println("--- COMPRA REALIZADA COM SUCESSO ---");
            System.out.println("Cliente: " + ingresso.getCliente().getNome());
            System.out.println("Filme: " + ingresso.getSessao().getFilme().getTitulo());
            System.out.println("Horário: " + ingresso.getSessao().getHorario().format(formatador));
            System.out.println("Sala: " + ingresso.getSessao().getSala().getNumero());
            System.out.println("Tipo de Ingresso: " + ingresso.getTipo());
            System.out.println("Atendido por: " + ingresso.getFuncionario().getNome());
        } else {
            System.out.println("Não é possível vender o ingresso. A sessão já foi encerrada.");
        }

        leitor.close();
    }
}