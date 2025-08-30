package veiculo;

public abstract class Veiculo {
    protected String numeroPlaca;
    protected String fabricante;

    public Veiculo(String numeroPlaca, String fabricante) {
        this.numeroPlaca = numeroPlaca;
        this.fabricante = fabricante;
    }

    public abstract void calcularIPVA();

    public void exibirDetalhes() {
    	System.out.println("Veiculo - Numero da Placa:"+ numeroPlaca + "Fabricante:" + fabricante);
    }
}