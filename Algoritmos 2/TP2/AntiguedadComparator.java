package aed;
import java.util.Comparator;

import aed.BestEffort.Nodo;

public class AntiguedadComparator implements Comparator<Nodo>{
    @Override
    public int compare(Nodo n1, Nodo n2){
    return Integer.compare(n2.traslado.timestamp, n1.traslado.timestamp);
    }
}