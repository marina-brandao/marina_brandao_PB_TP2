import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BibliotecaService biblioteca = new BibliotecaService();
        Scanner scanner = new Scanner(System.in);

        try {
            biblioteca.cadastrarLivro("Harry Potter", "JK Rowling", "ISBN-01");
            biblioteca.cadastrarExemplar("ISBN-01", "PAT-01", "Novo");

            biblioteca.cadastrarLivro("Senhor dos aneis", "JRR Tolkien", "ISBN-02");
            biblioteca.cadastrarExemplar("ISBN-02", "PAT-02", "Bom");

            biblioteca.cadastrarMembro("Marina Brandao", "ALU-01", TipoMembro.Aluno);
            biblioteca.cadastrarMembro("Ariel", "PROF-01", TipoMembro.Professor);
        } catch (Exception e) {
            System.out.println("Erro ao carregar dados iniciais: " + e.getMessage());
        }

        int opcao = -1;

        do {
            System.out.println("\n------- SISTEMA DE BIBLIOTECA -------");
            System.out.println("1 - Cadastrar Livro e Exemplar");
            System.out.println("2 - Consultar Acervo");
            System.out.println("3 - Solicitar Empréstimo");
            System.out.println("4 - Registrar Devolução");
            System.out.println("5 - Solicitar Reserva");
            System.out.println("6 - Listar Multas Pendentes");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        System.out.print("Título: ");
                        String titulo = scanner.nextLine();
                        System.out.print("Autor: ");
                        String autor = scanner.nextLine();
                        System.out.print("ISBN: ");
                        String isbn = scanner.nextLine();
                        biblioteca.cadastrarLivro(titulo, autor, isbn);

                        System.out.print("Código de patrimônio do 1º exemplar: ");
                        String pat = scanner.nextLine();
                        biblioteca.cadastrarExemplar(isbn, pat, "Novo");

                        System.out.println("Livro e exemplar cadastrados com sucesso!");
                        break;

                    case 2:
                        System.out.println("\n--- ACERVO DA BIBLIOTECA ---");
                        for (Livro livro : biblioteca.consultarAcervo()) {
                            System.out.println(livro);
                            for (Exemplar ex : livro.getExemplares()) {
                                System.out.println("  * " + ex);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Matrícula do membro (ex: ALU-01 ou PROF-01): ");
                        String matEmp = scanner.nextLine();
                        System.out.print("Código de patrimônio (ex: PAT-01): ");
                        String patEmp = scanner.nextLine();

                        Emprestimo emp = biblioteca.solicitarEmprestimo(matEmp, patEmp);
                        System.out.println("Empréstimo realizado! Devolver até: " + emp.getPrazoDevolucao());
                        break;

                    case 4:
                        System.out.print("Código de patrimônio do exemplar: ");
                        String patDev = scanner.nextLine();
                        System.out.print("Quantos dias após a retirada está devolvendo? ");
                        int dias = Integer.parseInt(scanner.nextLine());

                        LocalDate dataDevolucao = LocalDate.now().plusDays(dias);
                        double multa = biblioteca.registrarDevolucao(patDev, dataDevolucao);

                        if (multa > 0) {
                            System.out.println("Devolução com atraso! Multa gerada: R$ " + multa);
                        } else {
                            System.out.println("Devolução realizada dentro do prazo. Sem multa!");
                        }
                        break;

                    case 5:
                        System.out.print("Matrícula do membro: ");
                        String matRes = scanner.nextLine();
                        System.out.print("ISBN do livro (ex: ISBN-01): ");
                        String isbnRes = scanner.nextLine();

                        biblioteca.solicitarReserva(matRes, isbnRes);
                        System.out.println("Reserva registrada com sucesso!");
                        break;

                    case 6:
                        System.out.println("\n--- MULTAS PENDENTES ---");
                        for (Multa m : biblioteca.verificarMultasPendentes()) {
                            System.out.println(m);
                        }
                        break;

                    case 0:
                        System.out.println("Saindo do sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("[Erro] Digite um número válido.");
            } catch (Exception e) {
                // Captura de exceções de negócio (CadastroDuplicado, LimiteEmprestimo, etc.)
                System.out.println("[Aviso] " + e.getMessage());
            }

        } while (opcao != 0);

        scanner.close();
    }
}