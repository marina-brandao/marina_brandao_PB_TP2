public class Aluno extends Membro {
    public Aluno(String nome, String matricula) {
        super(nome, matricula, TipoMembro.Aluno);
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
        return "Aluno: " + getNome() + " (Matrícula: " + getMatricula() + ")";
    }
}