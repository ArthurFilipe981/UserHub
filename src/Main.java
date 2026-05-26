import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;

/**
 * Projeto: UserHub v1.0
 * Descrição: Sistema de gestão de usuários com persistência em arquivos e processamento funcional.
 */
public class Main {

    // Define o nome do arquivo onde os dados serão armazenados permanentemente
    private static final String ARQUIVO_DADOS = "usuarios.txt";

    public static void salvarEmArquivo(ArrayList<Usuario> cadastro) {
        // Usa try-with-resources para garantir que o arquivo seja fechado automaticamente
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARQUIVO_DADOS))) {
            for (Usuario u : cadastro) {
                writer.println(u.getNick() + ";" + u.getEmail() + ";" + u.getSenha());
            }
            System.out.println(">> Dados sincronizados com o banco local.");
        } catch (IOException e) {
            System.err.println("Erro ao persistir dados: " + e.getMessage());
        }
    }

    public static void carregarDeArquivo(ArrayList<Usuario> cadastro) {
        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO_DADOS))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 3) {
                    cadastro.add(new Usuario(partes[0], partes[1], partes[2]));
                }
            }
            System.out.println(">> Usuários carregados com sucesso!");
        } catch (IOException e) {
            System.out.println(">> Nenhum arquivo de dados encontrado. Iniciando lista vazia.");
        }
    }

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("   BEM-VINDO AO USERHUB v1.0       ");
        System.out.println("====================================");

        ArrayList<Usuario> cadastro = new ArrayList<>();
        carregarDeArquivo(cadastro);

        Scanner sc = new Scanner(System.in);
        boolean executando = true;

        while(executando){
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1- Cadastrar\n2- Listar\n3- Sair\n4- Buscar\n5- Filtrar Emails\n6- Remover Usuário\n7- Salvar\n8- Apagar o salvamento");
            String oqfazer = sc.nextLine();

            switch (oqfazer){
                case "1":
                    System.out.print("Nome: "); String no = sc.nextLine();
                    System.out.print("Email: "); String ema = sc.nextLine();
                    System.out.print("Senha: "); String sen = sc.nextLine();

                    if (no.isEmpty() || ema.isEmpty() || sen.isEmpty()) {
                        System.out.println("Erro: Campos vazios não permitidos.");
                    } else {
                        cadastro.add(new Usuario(no, ema, sen));
                        salvarEmArquivo(cadastro); // Auto-save
                        System.out.println("Sucesso: Usuário adicionado!");
                    }
                    break;

                case "2":
                    System.out.println("\n--- Lista de Usuários ---");
                    cadastro.forEach(u -> System.out.println("Nick: " + u.getNick() + " | Email: " + u.getEmail()));
                    break;

                case "3":
                    executando = false;
                    System.out.println("Encerrando UserHub...");
                    break;

                case "4":
                    System.out.print("Nome para busca: ");
                    String nomeBusca = sc.nextLine();
                    // Exemplo de busca usando Stream para maior elegância
                    List<Usuario> encontrados = cadastro.stream()
                            .filter(u -> u.getNick().equalsIgnoreCase(nomeBusca))
                            .collect(Collectors.toList());

                    if (encontrados.isEmpty()) System.out.println("Nenhum usuário encontrado.");
                    else encontrados.forEach(u -> System.out.println("Encontrado: " + u.getNick() + " (" + u.getEmail() + ")"));
                    break;

                case "5":
                    System.out.print("Mínimo de caracteres no Nick: ");
                    int minimo = Integer.parseInt(sc.nextLine());

                    List<String> emails = cadastro.stream()
                            .filter(u -> u.getNick().length() >= minimo)
                            .map(Usuario::getEmail) // Referência de método (mais limpo)
                            .collect(Collectors.toList());

                    System.out.println("Emails filtrados: " + emails);
                    break;

                case "6":
                    System.out.print("Nick do usuário para remover: ");
                    String nick = sc.nextLine();
                    if (cadastro.removeIf(u -> u.getNick().equalsIgnoreCase(nick))) {
                        salvarEmArquivo(cadastro); // Auto-save
                        System.out.println("Removido com sucesso!");
                    } else {
                        System.out.println("Usuário não encontrado.");
                    }
                    break;

                case "7":
                    salvarEmArquivo(cadastro);
                    break;

                case "8":
                    java.io.File arquivo = new java.io.File("usuarios.txt");
                    if (arquivo.delete()) {
                        cadastro.clear(); // Limpa também a lista na memória do programa
                        System.out.println("Arquivo de dados deletado com sucesso!");
                    } else {
                        System.out.println("O arquivo não existe ou não pôde ser deletado.");
                    }
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }
        sc.close();
    }
}