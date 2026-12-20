package aed;


public class Ciudad {
    private int id;
    private int ganancia;
    private int perdida;
    private int superavit;

    public Ciudad(int n){
        id = n;
        ganancia = 0;
        perdida = 0;
        superavit = 0;
    }

    public int superavit() {return superavit;}
    public int id() {return id;}
    public int ganancia() { return ganancia; }
    public int perdida() { return perdida; }
    public void modificarGanancia(int g) { ganancia += g; }
    public void modificarPerdida(int p) { perdida += p; }
}