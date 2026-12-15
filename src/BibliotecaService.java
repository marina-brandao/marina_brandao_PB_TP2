import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BibliotecaService {
    private Map<String, Livro> livros = new HashMap<>();
    private Map<String, Membro> membros = new HashMap<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();

    public Livro cadastrarLivro(String titulo, String autor, String isbn) throws CadastroDuplicadoException {
        if (livros.containsKey(isbn)) {
            throw new CadastroDuplicadoException("Já existe um livro com o ISBN: " + isbn);
        }
        Livro livro = new Livro(titulo, autor, isbn);
        livros.put(isbn, livro);
        return livro;
    }

    public void cadastrarExemplar(String isbn, String codigoPatrimonio, String estado)
            throws CadastroDuplicadoException {
        Livro livro = livros.get(isbn);
        if (livro == null) {
            throw new IllegalArgumentException("Livro não encontrado para o ISBN: " + isbn);
        }

        // Verifica se o código de patrimônio já existe em algum livro
        for (Livro l : livros.values()) {
            for (Exemplar ex : l.getExemplares()) {
                if (ex.getCodigoPatrimonio().equalsIgnoreCase(codigoPatrimonio)) {
                    throw new CadastroDuplicadoException("Código de patrimônio já cadastrado: " + codigoPatrimonio);
                }
            }
        }

        Exemplar novoExemplar = new Exemplar(codigoPatrimonio, estado, livro);
        livro.adicionarExemplar(novoExemplar);
    }

    public void cadastrarMembro(String nome, String matricula, TipoMembro tipo)
            throws CadastroDuplicadoException {
        if (membros.containsKey(matricula)) {
            throw new CadastroDuplicadoException("Matrícula já cadastrada: " + matricula);
        }

        Membro membro;
        if (tipo == TipoMembro.Aluno) {
            membro = new Aluno(nome, matricula);
        } else if (tipo == TipoMembro.Professor) {
            membro = new Professor(nome, matricula);
        } else {
            membro = new Funcionario(nome, matricula);
        }

        membros.put(matricula, membro);
    }

    public Emprestimo solicitarEmprestimo(String matricula, String codigoPatrimonio)
            throws LimiteEmprestimoExcedidoException, ExemplarIndisponivelException {
        Membro membro = membros.get(matricula);
        if (membro == null) {
            throw new IllegalArgumentException("Membro não encontrado: " + matricula);
        }

        // Regra de negócio: limite de empréstimos ativos (polimórfico por tipo de membro)
        if (!membro.podeEmprestar()) {
            throw new LimiteEmprestimoExcedidoException(
                    "Limite de " + membro.getLimiteEmprestimos() + " empréstimos ativos atingido!");
        }

        // Busca o exemplar pelo código de patrimônio
        Exemplar exemplarEncontrado = null;
        for (Livro l : livros.values()) {
            for (Exemplar ex : l.getExemplares()) {
                if (ex.getCodigoPatrimonio().equalsIgnoreCase(codigoPatrimonio)) {
                    exemplarEncontrado = ex;
                    break;
                }
            }
        }

        if (exemplarEncontrado == null) {
            throw new IllegalArgumentException("Exemplar não encontrado: " + codigoPatrimonio);
        }
        if (!exemplarEncontrado.isDisponivel()) {
            throw new ExemplarIndisponivelException("O exemplar " + codigoPatrimonio + " já está emprestado!");
        }

        exemplarEncontrado.setDisponivel(false);
        Emprestimo emprestimo = new Emprestimo(exemplarEncontrado, membro, LocalDate.now());
        membro.adicionarEmprestimo(emprestimo);
        emprestimos.add(emprestimo);

        return emprestimo;
    }

    public double registrarDevolucao(String codigoPatrimonio, LocalDate dataDev) {
        Emprestimo emprestimoAtivo = null;
        for (Emprestimo emp : emprestimos) {
            if (emp.isAtivo() && emp.getExemplar().getCodigoPatrimonio().equalsIgnoreCase(codigoPatrimonio)) {
                emprestimoAtivo = emp;
                break;
            }
        }

        if (emprestimoAtivo == null) {
            throw new IllegalArgumentException("Nenhum empréstimo ativo para o exemplar: " + codigoPatrimonio);
        }

        double valorMulta = emprestimoAtivo.registrarDevolucao(dataDev);
        emprestimoAtivo.getExemplar().setDisponivel(true);
        emprestimoAtivo.getMembro().removerEmprestimo(emprestimoAtivo);

        return valorMulta;
    }

    public Reserva solicitarReserva(String matricula, String isbn) throws ReservaInvalidaException {
        Membro membro = membros.get(matricula);
        Livro livro = livros.get(isbn);

        if (membro == null || livro == null) {
            throw new IllegalArgumentException("Membro ou livro não encontrado.");
        }

        // Regra de negócio: só reserva se todos os exemplares estiverem emprestados
        if (!livro.isEmprestado()) {
            throw new ReservaInvalidaException("Reserva negada: há exemplares disponíveis no acervo.");
        }

        Reserva reserva = new Reserva(livro, membro, LocalDate.now());
        livro.adicionarReserva(reserva);
        membro.adicionarReserva(reserva);
        reservas.add(reserva);

        return reserva;
    }

    public List<Livro> consultarAcervo() {
        return new ArrayList<>(livros.values());
    }

    public List<Multa> verificarMultasPendentes() {
        List<Multa> pendentes = new ArrayList<>();
        for (Emprestimo emp : emprestimos) {
            if (emp.getMulta() != null && !emp.getMulta().isPaga()) {
                pendentes.add(emp.getMulta());
            }
        }
        return pendentes;
    }
}