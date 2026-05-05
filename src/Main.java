public class Main {

    public static void main(String[] args) {

        // Singleton
        SingletonLazy s1 = SingletonLazy.getInstancia();
        SingletonLazy s2 = SingletonLazy.getInstancia();
        System.out.println(s1 == s2);

        // Strategy
        Robo robo = new Robo();
        robo.setComportamento(new ComportamentoNormal());
        robo.mover();

        robo.setComportamento(new ComportamentoAgressivo());
        robo.mover();

        // Facade
        Facade facade = new Facade();
        facade.migrarCliente("Gabriel");
    }
}