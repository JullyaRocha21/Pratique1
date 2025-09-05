import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class GerenciadorEventos{
    private List<Evento> eventos;
    private final String ARQUIVO = "events.data";
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public GerenciadorEventos(){
        eventos = new ArrayList<>();
        carregarEventos();
    }

    public void cadastrarEvento(Evento evento){
        eventos.add(evento);
        salvarEventos();
    }

    public void listarEventos(){
        if (eventos.isEmpty()){
            System.out.println("Nenhum evento cadastrado.");
        } else {
            eventos.sort(Comparator.comparing(Evento::getHorario));
            for (int i = 0; i < eventos.size(); i++) {
                System.out.println((i + 1) + " - " + eventos.get(i));
            }
        }
    }

    public Evento getEvento(int indice){
        if (indice >= 0 && indice < eventos.size()){
            return eventos.get(indice);
        }
        return null;
    }

    private void salvarEventos(){
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARQUIVO))){
            for (Evento e : eventos){
                pw.println(e.getNome() + ";" + e.getEndereco() + ";" + e.getCategoria() + ";" +
                        e.getHorario().format(formatter) + ";" + e.getDescricao());
            }
        } catch (IOException e){
            System.out.println("Erro ao salvar eventos: " + e.getMessage());
        }
    }

    private void carregarEventos(){
        File file = new File(ARQUIVO);
        if (!file.exists()){
            eventos = new ArrayList<>();
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))){
            String linha;
            while ((linha = br.readLine()) != null){
                String[] dados = linha.split(";");
                if (dados.length == 5){
                    String nome = dados[0];
                    String endereco = dados[1];
                    String categoria = dados[2];
                    LocalDateTime horario = LocalDateTime.parse(dados[3], formatter);
                    String descricao = dados[4];
                    eventos.add(new Evento(nome, endereco, categoria, horario, descricao));
                }
            }
        } catch (IOException e){
            System.out.println("Erro ao carregar eventos: " + e.getMessage());
            eventos = new ArrayList<>();
        }
    }
}
