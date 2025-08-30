package financas;

public class Receita extends Transacao implements Categoria {
    private String categoria;

    public Receita(String descricao, double valor) {
        super(descricao, valor);
    }

    @Override
    public void exibirDetalhes() {
    	System.out.println("Transacao - Receita - Descrição: " + descricao +
                " | Valor: R$" + valor +
                " | Categoria: " + (categoria != null ? categoria : "Sem categoria"));
    }

    @Override
    public boolean validar() {
        return valor > 0;
    }

    @Override
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String getCategoria() {
        return categoria;
    }
}
