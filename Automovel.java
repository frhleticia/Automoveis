public class Automovel {
    private byte numRodas;
    private int velMax;
    private boolean ligado;

    public Automovel(byte numRodas, int velMax) {
        this.numRodas = numRodas;
        this.velMax = velMax;
    }

    public byte getNumRodas() {
        return numRodas;
    }

    public void setNumRodas(byte numRodas) {
        this.numRodas = numRodas;
    }

    public int getVelMax() {
        return velMax;
    }

    public void setVelMax(int velMax) {
        this.velMax = velMax;
    }

    public boolean getLigado() {
        return ligado;
    }

    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    public void mostrarAutomovel(){
        System.out.println("Numero Rodas: " + this.numRodas + "\nVelMax: " + this.velMax + "\nLigado: " + this.ligado + "\n");
    }

    public void ligar(){
        this.setLigado(true);
        System.out.println("Automóvel ligado.");
    }

    public void desligar(){
        this.setLigado(false);
        System.out.println("Automóvel desligado.");
    }
}
