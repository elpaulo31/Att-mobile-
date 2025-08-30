package dispositivo;

public class Computador extends Dispositivo {
    private boolean caboEthernet;

    public Computador(String nome, boolean caboEthernet) {
        super(nome);
        this.caboEthernet = caboEthernet;
    }

    @Override
    public void conectarInternet() {
        if (caboEthernet) {
        	System.out.println("Dispositivo" + nome + " conectado via cabo Ethernet.");
        } else {
        	System.out.println("Dispositivo" + nome + " conectado via Wi-Fi.");
        }
    }

    @Override
    public int velocidadeConexaoMbps() {
        return caboEthernet ? 200 : 80;
    }
}
