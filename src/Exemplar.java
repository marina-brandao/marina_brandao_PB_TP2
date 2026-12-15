public class Exemplar {
    private String codigoPatrimonio;
    private String estadoConservacao;
    private boolean disponivel;
    private Livro livro;

    public Exemplar(String codigoPatrimonio, String estadoConservacao, Livro livro) {
        if (codigoPatrimonio == null || codigoPatrimonio.trim().isEmpty()) {
            throw new IllegalArgumentException("O código de patrimônio é obrigatório.");
        }
        if (estadoConservacao == null || estadoConservacao.trim().isEmpty()) {
            throw new IllegalArgumentException("O estado de conservação é obrigatório.");
        }
        if (livro == null) {
            throw new IllegalArgumentException("O exemplar deve estar vinculado a um livro.");
        }
        this.codigoPatrimonio = codigoPatrimonio.trim();
        this.estadoConservacao = estadoConservacao.trim();
        this.livro = livro;
        this.disponivel = true;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public String getEstadoConservacao() {
        return estadoConservacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disp) {
        this.disponivel = disp;
    }

    public Livro getLivro() {
        return livro;
    }

    @Override
    public String toString() {
        return "Exemplar [" + codigoPatrimonio + "] - " + livro.getTitulo()
                + " (" + estadoConservacao + ") | " + (disponivel ? "Disponível" : "Emprestado");
    }
}