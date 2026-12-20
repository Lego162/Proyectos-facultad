package aed;
import java.util.Comparator;

import aed.BestEffort.Nodo;

public class RedituabilidadComparator implements Comparator<Nodo>{
    @Override
    public int compare(Nodo n1, Nodo n2){
        if (n1.traslado.gananciaNeta == n2.traslado.gananciaNeta) {
            if(n1.traslado.id < n2.traslado.id) {
                return 1;
            }
            else {
                return -1;
            }
        }
        else {
            if(n1.traslado.gananciaNeta > n2.traslado.gananciaNeta) {
                return 1;
            }
            else {
                return -1;
            }
        }
    }
}


