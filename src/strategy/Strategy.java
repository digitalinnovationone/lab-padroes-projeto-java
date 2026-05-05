public interface Comportamento {
    void mover();
}
public class ComportamentoNormal implements Comportamento {
    public void mover() {
        System.out.println("Movendo normalmente");
    }
}
public class ComportamentoAgressivo implements Comportamento {
    public void mover() {
        System.out.println("Movendo agressivamente");
    }
}
public class Robo {

    private Comportamento comportamento;

    public void setComportamento(Comportamento comportamento) {
        this.comportamento = comportamento;
    }

    public void mover() {
        comportamento.mover();
    }
}