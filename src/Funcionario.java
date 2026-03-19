import java.time.LocalDate;
import java.time.Period;

public class Funcionario {
    private String nome;
    private LocalDate dataNascimento;
    private double salario;
    private TipoContratacao tipoContratacao;

    public Funcionario(String nome, LocalDate dataNascimento, double salario, TipoContratacao tipoContratacao) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.salario = salario;
        this.tipoContratacao = tipoContratacao;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public double getSalario() {
        return salario;
    }

    public TipoContratacao getTipoContratacao() {
        return tipoContratacao;
    }

    public int getIdade() {
        return Period.between(this.dataNascimento, LocalDate.now()).getYears();
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "nome='" + nome + '\'' +
                ", dataNascimento=" + dataNascimento +
                ", salario=R$" + String.format("%.2f", salario) +
                ", tipoContratacao=" + tipoContratacao +
                ", idade=" + getIdade() +
                '}';
    }
}