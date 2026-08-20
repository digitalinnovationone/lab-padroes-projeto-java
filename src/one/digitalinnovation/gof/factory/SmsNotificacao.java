package one.digitalinnovation.gof.factory;

public class SmsNotificacao implements Notificacao {
    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando SMS com a mensagem: " + mensagem);
    }
}
