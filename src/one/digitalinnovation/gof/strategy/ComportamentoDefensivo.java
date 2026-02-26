package one.digitalinnovation.gof.strategy;

public class ComportamentoDefensivo implements Comportamento {

    @Override
    public String mover() {
        return "Movendo-se defensivamente...";
    }
}
