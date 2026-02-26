package one.digitalinnovation.gof.strategy;

public class ComportamentoNormal implements Comportamento {

    @Override
    public String mover() {
        return "Movendo-se normalmente...";
    }
}
