package one.digitalinnovation.gof.strategy;

public class ComportamentoFactory {

    public static Comportamento criar(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "agressivo" -> new ComportamentoAgressivo();
            case "defensivo" -> new ComportamentoDefensivo();
            default          -> new ComportamentoNormal();
        };
    }
}