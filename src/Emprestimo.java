import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private Exemplar exemplar;
    private Membro membro;
    private LocalDate dataRetirada;
    private LocalDate prazoDevolucao;
    private LocalDate dataDevolucaoEfetiva;
    private Multa multa;
    private boolean ativo;

    public Emprestimo(Exemplar exemplar, Membro membro, LocalDate dataRetirada) {
        if (exemplar == null || membro == null || dataRetirada == null) {
            throw new IllegalArgumentException("Exemplar, membro e data de retirada são obrigatórios.");
        }
        this.exemplar = exemplar;
        this.membro = membro;
        this.dataRetirada = dataRetirada;
        // Polimorfismo: o prazo é definido dinamicamente pela subclasse de Membro
        this.prazoDevolucao = dataRetirada.plusDays(membro.getPrazoDevolucaoDias());
        this.ativo = true;
    }

    public Exemplar getExemplar() {
        return exemplar;
    }

    public Membro getMembro() {
        return membro;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public LocalDate getPrazoDevolucao() {
        return prazoDevolucao;
    }

    public Multa getMulta() {
        return multa;
    }

    public double registrarDevolucao(LocalDate dataDev) {
        if (dataDev == null || dataDev.isBefore(dataRetirada)) {
            throw new IllegalArgumentException("Data de devolução inválida.");
        }
        this.dataDevolucaoEfetiva = dataDev;
        this.ativo = false;

        long diasAtraso = ChronoUnit.DAYS.between(prazoDevolucao, dataDev);
        if (diasAtraso > 0) {
            this.multa = new Multa(this, (int) diasAtraso);
            return this.multa.calcular();
        }
        return 0.0;
    }

    public boolean isAtivo() {
        return ativo;
    }
}