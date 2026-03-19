import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        Empresa empresa1 = new Empresa("Tech Solutions", Arrays.asList(
                new Funcionario("Ana", LocalDate.of(1980, 5, 10), 2800.00, TipoContratacao.CLT),
                new Funcionario("Bruno", LocalDate.of(1999, 3, 15), 4500.00, TipoContratacao.CLT),
                new Funcionario("Carlos", LocalDate.of(1978, 8, 20), 3000.00, TipoContratacao.PJ),
                new Funcionario("Daniela", LocalDate.of(2003, 1, 5), 3200.00, TipoContratacao.CLT),
                new Funcionario("Eduardo", LocalDate.of(2002, 7, 30), 5200.00, TipoContratacao.CLT)
        ));

        Empresa empresa2 = new Empresa("Inova Corp", Arrays.asList(
                new Funcionario("Fernanda", LocalDate.of(1985, 11, 12), 2500.00, TipoContratacao.CLT),
                new Funcionario("Gabriel", LocalDate.of(1976, 9, 9), 2900.00, TipoContratacao.CLT),
                new Funcionario("Helena", LocalDate.of(2004, 2, 28), 6000.00, TipoContratacao.CLT),
                new Funcionario("Igor", LocalDate.of(1998, 6, 18), 2700.00, TipoContratacao.ESTAGIARIO),
                new Funcionario("Juliana", LocalDate.of(2005, 12, 1), 4800.00, TipoContratacao.CLT)
        ));

        List<Empresa> empresas = Arrays.asList(empresa1, empresa2);

        System.out.println("=== Funcionários nascidos entre 1975 e 1985 com salário <= R$3000,00 ===");
        List<Funcionario> filtrados = filtrarFuncionariosPorNascimentoESalario(empresas);
        filtrados.forEach(System.out::println);

        System.out.println("\n=== Soma dos números pares ===");
        List<Integer> numeros = Arrays.asList(10, 7, 4, 3, 8, 11, 2);
        int somaPares = somarNumerosPares(numeros);
        System.out.println("Lista: " + numeros);
        System.out.println("Soma dos pares: " + somaPares);

        System.out.println("\n=== 30 maiores salários de funcionários CLT com menos de 25 anos ===");
        List<Double> maioresSalarios = buscar30MaioresSalariosCltMenoresDe25(empresas);
        maioresSalarios.forEach(salario ->
                System.out.println("R$" + String.format("%.2f", salario))
        );
    }

    public static List<Funcionario> filtrarFuncionariosPorNascimentoESalario(List<Empresa> empresas) {
        LocalDate inicio = LocalDate.of(1975, 1, 1);
        LocalDate fim = LocalDate.of(1985, 12, 31);

        return empresas.stream()
                .flatMap(empresa -> empresa.getFuncionarios().stream())
                .filter(funcionario -> !funcionario.getDataNascimento().isBefore(inicio)
                        && !funcionario.getDataNascimento().isAfter(fim))
                .filter(funcionario -> funcionario.getSalario() <= 3000.00)
                .collect(Collectors.toList());
    }

    public static int somarNumerosPares(List<Integer> numeros) {
        return numeros.stream()
                .filter(numero -> numero % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    public static List<Double> buscar30MaioresSalariosCltMenoresDe25(List<Empresa> empresas) {
        return empresas.stream()
                .flatMap(empresa -> empresa.getFuncionarios().stream())
                .filter(funcionario -> funcionario.getTipoContratacao() == TipoContratacao.CLT)
                .filter(funcionario -> funcionario.getIdade() < 25)
                .map(Funcionario::getSalario)
                .sorted(Comparator.reverseOrder())
                .limit(30)
                .collect(Collectors.toList());
    }
}