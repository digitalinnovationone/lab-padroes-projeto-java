package one.digitalinnovation.gof.observer;

public class ConsoleObserver implements Observer {
    @Override
    public void update(String acao) {
        System.out.println("Notificação: O robô executou a ação -> " + acao);
    }
}
