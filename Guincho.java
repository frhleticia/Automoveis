public class Guincho extends Automovel {

    public Guincho(byte numRodas, int velMax) {
        super(numRodas, velMax);
    }

    public void carregarAutomovel(Automovel automovel) {
        if (automovel.getLigado()) {
            System.out.println("Guincho não pode carregar automóveis ligados.");
        } else {
            System.out.println("Guincho está carregando um automóvel.");
        }
    }
}