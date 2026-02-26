package one.digitalinnovation.gof.strategy;

import one.digitalinnovation.gof.observer.Observer;
import java.util.ArrayList;
import java.util.List;

public class Robo {
    
    private Comportamento comportamento;
    private List<Observer> observers = new ArrayList<>();

    public void setComportamento(Comportamento comportamento) {
        this.comportamento = comportamento;
    }
    
    public void mover() {
        String acao = comportamento.mover();
        notifyObservers(acao);
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    private void notifyObservers(String acao) {
        for (Observer obs : observers) {
            obs.update(acao);
        }
    }
}