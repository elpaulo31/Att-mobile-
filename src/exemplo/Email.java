package exemplo;


public class Email implements Notificacao{
    private String enderecoEmail;

    public Email(String enderecoEmail) {
        this.enderecoEmail = enderecoEmail;
    }

    @Override
    public void enviarmensagem(String mensagem) {
    	System.out.println("Notificacao - enviando email para" + enderecoEmail+ ":" + mensagem);
    }
}
