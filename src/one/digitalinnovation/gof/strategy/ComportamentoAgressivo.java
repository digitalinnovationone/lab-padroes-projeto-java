package one.digitalinnovation.gof.strategy;

public class ComportamentoAgressivo implements Comportamento {

    @Override
    public String mover() {
        return "Movendo-se agressivamente...";
    }
}
