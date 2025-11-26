public class CarroAutomatico extends Automovel{
    private boolean freioPressionado;

    CarroAutomatico(byte numRodas, int velMax) {
        super(numRodas, velMax);
    }

    public void pressionarFreio(){
        freioPressionado= true;
        System.out.println("Freio puxado com sucesso.");
    }

    @Override
    public void ligar(){
        if(freioPressionado){
            this.setLigado(true);
            System.out.println("Carro ligado com sucesso.");
        } else {
            this.setLigado(false);
            System.out.println("Pressione o freio para ligar o carro.");
        }
    }
}
