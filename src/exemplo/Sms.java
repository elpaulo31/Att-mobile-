package exemplo;

public class Sms implements Notificacao {
    private String numeroTelefone;

    public Sms(String numeroTelefone) {
        this.numeroTelefone = numeroTelefone;
    }

    @Override
    public void enviarmensagem(String mensagem) {
        System.out.println("Enviando SMS para " + numeroTelefone + ": " + mensagem);
    }
}