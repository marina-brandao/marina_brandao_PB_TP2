public class Multa {
    private static final double VALOR_PADRAO_DIA = 10.00; // Valor definido na especificação do TP1

    private Emprestimo emprestimo;
    private double valorPorDia;
    private int diasAtraso;
    private double valorTotal;
    private boolean paga;

    public Multa(Emprestimo emprestimo, int diasAtraso) {
        if (emprestimo == null || diasAtraso <= 0) {
            throw new IllegalArgumentException("Empréstimo inválido ou sem dias de atraso.");
        }
        this.emprestimo = emprestimo;
        this.valorPorDia = VALOR_PADRAO_DIA;
        this.diasAtraso = diasAtraso;
        this.valorTotal = calcular();
        this.paga = false;
    }

    public double calcular() {
        this.valorTotal = this.diasAtraso * this.valorPorDia;
        return this.valorTotal;
    }

    public void pagar() {
        this.paga = true;
    }

    public boolean isPaga() {
        return paga;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public Emprestimo getEmprestimo() {
        return emprestimo;
    }

    @Override
    public String toString() {
        return String.format("Multa: R$ %.2f (%d dias de atraso) - Status: %s",
                valorTotal, diasAtraso, paga ? "Paga" : "Pendente");
    }
}