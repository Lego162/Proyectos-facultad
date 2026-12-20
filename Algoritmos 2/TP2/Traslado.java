package aed;

public class Traslado {
    
    int id;
    int origen;
    int destino;
    int gananciaNeta;
    int timestamp;

    public Traslado(int id, int origen, int destino, int gananciaNeta, int timestamp){
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.gananciaNeta = gananciaNeta;
        this.timestamp = timestamp;
    }

    public int obtenerId(){
        return id;
    }

    public int obtenerOrigen(){
        return origen;
    }

    public int obtenerDestino(){
        return destino;
    }

    public int obtenerGananciaNeta(){
        return gananciaNeta;
    }

    public int obtenerTimeStamp(){
        return timestamp;
    }
}