import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Livro {
    private String titulo;
    private String autor;
    private String isbn;
    private List<Exemplar> exemplares;
    private List<Reserva> reservas;

    public Livro(String titulo, String autor, String isbn) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título do livro é obrigatório.");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("O autor do livro é obrigatório.");
        }
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("O ISBN do livro é obrigatório.");
        }
        this.titulo = titulo.trim();
        this.autor = autor.trim();
        this.isbn = isbn.trim();
        this.exemplares = new ArrayList<>();
        this.reservas = new ArrayList<>();
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void adicionarExemplar(Exemplar ex) {
        if (ex == null) {
            throw new IllegalArgumentException("Exemplar inválido.");
        }
        exemplares.add(ex);
    }

    public List<Exemplar> getExemplares() {
        return Collections.unmodifiableList(exemplares);
    }

    public List<Exemplar> getExemplaresDisponiveis() {
        List<Exemplar> disponiveis = new ArrayList<>();
        for (Exemplar ex : exemplares) {
            if (ex.isDisponivel()) {
                disponiveis.add(ex);
            }
        }
        return disponiveis;
    }

    public boolean isEmprestado() {
        if (exemplares.isEmpty()) {
            return false;
        }
        return getExemplaresDisponiveis().isEmpty();
    }

    public void adicionarReserva(Reserva r) {
        if (r != null) {
            reservas.add(r);
        }
    }

    public void removerReserva(Reserva r) {
        reservas.remove(r);
    }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (ISBN: " + isbn + " | Disponíveis: "
                + getExemplaresDisponiveis().size() + "/" + exemplares.size() + ")";
    }
}