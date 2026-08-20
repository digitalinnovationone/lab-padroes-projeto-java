package one.digitalinnovation.gof.factory;

public class EmailNotificacao implements Notificacao {
    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando EMAIL com a mensagem: " + mensagem);
    }
}
