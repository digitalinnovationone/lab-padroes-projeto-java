package one.digitalinnovation.gof.factory;

public class NotificacaoFactory {

    /**
     * Método fábrica responsável por instanciar a notificação correta.
     * 
     * @param tipo O tipo de notificação ("EMAIL" ou "SMS")
     * @return Uma instância válida de Notificacao
     * @throws IllegalArgumentException caso o tipo informado seja inválido ou nulo
     */
    public static Notificacao criarNotificacao(String tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo de notificação não pode ser nulo.");
        }

        // Utilizando o Switch Expression moderno do Java
        return switch (tipo.toUpperCase()) {
            case "EMAIL" -> new EmailNotificacao();
            case "SMS" -> new SmsNotificacao();
            default -> throw new IllegalArgumentException("Tipo de notificação desconhecido: " + tipo);
        };
    }
}
