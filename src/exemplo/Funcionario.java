package exemplo;

public abstract class Funcionario {
    protected String nome;
    protected double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }
    public abstract void calcularBonus();


    public void exibirDetalhes() {
    	System.out.println("Funcionario - Nome:"+ nome + "Salário: R$" + salario);
    }
}
