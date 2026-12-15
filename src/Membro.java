import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Membro {
    private String nome;
    private String matricula;
    private TipoMembro tipoMembro;
    private List<Emprestimo> emprestimosAtivos;
    private List<Reserva> reservas;

    public Membro(String nome, String matricula, TipoMembro tipoMembro) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do membro é obrigatório.");
        }
        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException("A matrícula do membro é obrigatória.");
        }
        if (tipoMembro == null) {
            throw new IllegalArgumentException("O tipo do membro é obrigatório.");
        }
        this.nome = nome.trim();
        this.matricula = matricula.trim();
        this.tipoMembro = tipoMembro;
        this.emprestimosAtivos = new ArrayList<>();
        this.reservas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public TipoMembro getTipoMembro() {
        return tipoMembro;
    }

    public abstract int getPrazoDevolucaoDias();

    public abstract int getLimiteEmprestimos();

    public boolean podeEmprestar() {
        return emprestimosAtivos.size() < getLimiteEmprestimos();
    }

    public void adicionarEmprestimo(Emprestimo e) {
        if (e != null && !emprestimosAtivos.contains(e)) {
            emprestimosAtivos.add(e);
        }
    }

    public void removerEmprestimo(Emprestimo e) {
        emprestimosAtivos.remove(e);
    }

    public int getEmprestimosAtivosCount() {
        return emprestimosAtivos.size();
    }

    public void adicionarReserva(Reserva r) {
        if (r != null && !reservas.contains(r)) {
            reservas.add(r);
        }
    }

    public List<Reserva> getReservas() {
        return Collections.unmodifiableList(reservas);
    }
}