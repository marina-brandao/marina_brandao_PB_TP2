public class Professor extends Membro {
    public Professor(String nome, String matricula) {
        super(nome, matricula, TipoMembro.Professor);
    }

    @Override
    public int getPrazoDevolucaoDias() {
        return 21; // Prazo estendido polimorficamente para docentes
    }

    @Override
    public int getLimiteEmprestimos() {
        return 5; // Limite ampliado polimorficamente para docentes
    }

    @Override
    public String toString() {
        return "Professor: " + getNome() + " (Matrícula: " + getMatricula() + ")";
    }
}