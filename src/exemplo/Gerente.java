package exemplo;

public class Gerente extends Funcionario{
    private double bonus;

    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void calcularBonus() {
        bonus = salario * 0.2;
        System.out.println("Funcionario - Gerente: " + nome + "Nome:"+ "Bonus: R$" + bonus);
    }
}