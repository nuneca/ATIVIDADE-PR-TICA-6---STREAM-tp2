package br.com.empresa;

import java.util.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<>(Arrays.asList(
                new Funcionario("Ana Lima",      "TI",       4500.00, 12),
                new Funcionario("Bruno Souza",   "RH",       2800.00,  5),
                new Funcionario("Carlos Melo",   "TI",       6200.00, 15),
                new Funcionario("Diana Rocha",   "Financeiro",3200.00,  8),
                new Funcionario("Eduardo Nunes", "RH",       1900.00,  2),
                new Funcionario("Fernanda Dias", "Financeiro",5100.00, 11),
                new Funcionario("Gabriel Costa", "TI",       3800.00,  7),
                new Funcionario("Helena Martins","Financeiro",2500.00,  3)
        ));


        System.out.println("=== Funcionários com salário > R$ 3000 ===");
        funcionarios.stream()
                .filter(f -> f.getSalario() > 3000)
                .forEach(System.out::println);

        System.out.println("\n=== Aumento de 5% para quem tem mais de 10 anos de serviço ===");
        funcionarios.stream()
                .filter(f -> f.getAnosDeServico() > 10)
                .forEach(f -> {
                    double novoSalario = f.getSalario() * 1.05;
                    f.setSalario(novoSalario);
                    System.out.println(f.getNome() + " → Novo salário: R$ "
                            + String.format("%.2f", f.getSalario()));
                });

        System.out.println("\n=== Funcionários em ordem alfabética ===");
        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(System.out::println);

        double totalSalarios = funcionarios.stream()
                .mapToDouble(Funcionario::getSalario)
                .sum();
        System.out.printf("%n=== Total gasto com salários: R$ %.2f ===%n", totalSalarios);

        System.out.println("\n=== Média salarial por departamento ===");
        Map<String, Double> mediaPorDepto = funcionarios.stream()
                .collect(Collectors.groupingBy(
                        Funcionario::getDepartamento,
                        Collectors.averagingDouble(Funcionario::getSalario)
                ));
        mediaPorDepto.forEach((depto, media) ->
                System.out.printf("%-12s → Média: R$ %.2f%n", depto, media)
        );


        System.out.println("\n=== Funcionário com maior tempo de serviço ===");
        funcionarios.stream()
                .max(Comparator.comparingInt(Funcionario::getAnosDeServico))
                .ifPresent(f -> System.out.println(f.getNome()
                        + " com " + f.getAnosDeServico() + " anos"));

        System.out.println("\n=== Lista formatada ===");
        funcionarios.forEach(f ->
                System.out.printf("Funcionário: %s, Departamento: %s, Salário: R$ %.2f%n",
                        f.getNome(), f.getDepartamento(), f.getSalario())
        );
    }
}