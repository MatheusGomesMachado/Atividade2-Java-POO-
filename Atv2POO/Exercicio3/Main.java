package Exercicio3;

public class Main {
    public static void main(String[] args) {
        // Criando departamentos
        Departamento ti = new Departamento("TI");
        Departamento rh = new Departamento("RH");

        // Criando funcionários
        Funcionario f1 = new Funcionario("Alice", 4500.00, ti);
        Funcionario f2 = new Funcionario("Bruno", 3800.00, rh);
        Funcionario f3 = new Funcionario("Carla", 5200.00, ti);

        // Associando funcionários aos departamentos
        ti.adicionarFuncionario(f1);
        ti.adicionarFuncionario(f3);
        rh.adicionarFuncionario(f2);

        // Listando os funcionários de cada departamento
        ti.listarFuncionarios();
        System.out.println();
        rh.listarFuncionarios();
    }
}
