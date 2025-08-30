package investimento;


public class Renda extends Investimento implements Avaliavel {
    private double taxaAnual; 

    public Renda(String nome, double aporte, double taxaAnual) {
        super(nome, aporte);
        this.taxaAnual = taxaAnual;
    }

    @Override
    public void exibirDetalhes() {
    	System.out.println("Investimento - Renda Fixa - Nome: " + nome +
                " | Aporte: R$" + aporte +
                " | Taxa Anual: " + (taxaAnual * 100) + "%");
    }

    @Override
    public double calcularRetorno() {
        return aporte * taxaAnual; 
    }

    @Override
    public boolean precisaRevisao() {
        return taxaAnual <= 0;
    }
}

