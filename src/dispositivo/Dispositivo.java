package dispositivo;

public abstract class Dispositivo {
    protected String nome;
    protected boolean ligado;

    public Dispositivo(String nome) {
        this.nome = nome;
        this.ligado = false;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Dispositivo" + nome + " foi ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Dispositivo" + nome + " foi desligado.");
    }

    public abstract void conectarInternet();

    public abstract int velocidadeConexaoMbps();
}
