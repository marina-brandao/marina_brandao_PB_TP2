public class Funcionario extends Membro {
    public Funcionario(String nome, String matricula) {
        super(nome, matricula, TipoMembro.Funcionario);
    }

    @Override
    public int getPrazoDevolucaoDias() {
        return 14;
    }

    @Override
    public int getLimiteEmprestimos() {
        return 3;
    }

    @Override
    public String toString() {
        return "Funcionário: " + getNome() + " (Matrícula: " + getMatricula() + ")";
    }
}