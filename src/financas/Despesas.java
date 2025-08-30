package financas;


public class Despesas extends Transacao implements Categoria {
    private String categoria;

    public Despesas(String descricao, double valor) {
        super(descricao, valor);
    }

    @Override
    public void exibirDetalhes() {
    	System.out.println("Transacao - Despesa - Descrição: " + descricao +
                " | Valor: R$" + valor +
                " | Categoria: " + (categoria != null ? categoria : "Sem categoria"));
    }

    @Override
    public boolean validar() {
        return valor < 0; // despesa deve ser negativa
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