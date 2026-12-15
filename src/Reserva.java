import java.time.LocalDate;

public class Reserva {
    private Livro livro;
    private Membro membro;
    private LocalDate dataReserva;
    private boolean ativa;

    public Reserva(Livro livro, Membro membro, LocalDate dataReserva) {
        if (livro == null || membro == null || dataReserva == null) {
            throw new IllegalArgumentException("Livro, membro e data de reserva são obrigatórios.");
        }
        this.livro = livro;
        this.membro = membro;
        this.dataReserva = dataReserva;
        this.ativa = true;
    }

    public Livro getLivro() {
        return livro;
    }

    public Membro getMembro() {
        return membro;
    }

    public LocalDate getDataReserva() {
        return dataReserva;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void cancelar() {
        this.ativa = false;
    }
}