public class MotoPartidaPedal extends Automovel{
    private boolean aceleradorPuxado;

    public MotoPartidaPedal(byte numRodas, int velMax) {
        super(numRodas, velMax);
    }

    public void puxarAcelerador(){
        aceleradorPuxado= true;
        System.out.println("Acelerador puxado com sucesso.");
    }

    @Override
    public void ligar(){
        if(aceleradorPuxado){
            setLigado(true);
            System.out.println("Moto ligada com sucesso.");
        } else {
            System.out.println("Puxe o acelerador para ligar a moto.");
        }
    }
}
