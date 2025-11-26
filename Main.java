public class Main {
    public static void main(String[] args) {
        CarroAutomatico palio = new CarroAutomatico((byte) 4, 100);
        palio.mostrarAutomovel();
        palio.ligar();
        palio.pressionarFreio();
        palio.ligar();
        palio.mostrarAutomovel();

        MotoPartidaPedal scooter = new MotoPartidaPedal((byte) 2, 90);
        scooter.mostrarAutomovel();
        scooter.ligar();
        scooter.puxarAcelerador();
        scooter.ligar();

        Guincho guincho = new Guincho((byte) 6, 60);
        guincho.carregarAutomovel(scooter);

        scooter.desligar();

        guincho.carregarAutomovel(scooter);
    }
}