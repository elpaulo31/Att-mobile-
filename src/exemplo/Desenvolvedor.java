package exemplo;

public class Desenvolvedor extends Funcionario{

    private double bonus;

    public Desenvolvedor(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void calcularBonus() {
        bonus = salario * 0.1;
        System.out.println("Funcionario - Desenvolvedor: " + nome + "Nome:"+ "Bonus: R$" + bonus);
    }
}
