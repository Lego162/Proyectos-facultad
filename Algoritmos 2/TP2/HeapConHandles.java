package aed;

import java.util.ArrayList;
import java.util.Comparator;


public class HeapConHandles<T> {

    private Comparator<T> comparador; //Comparador del heap. 
    private ArrayList<Tupla> ArregloHeap; //Este es el arreglo correspondiente al Heap.

    // Handle con tuplas
    public class Handle{
        private Integer posicion;
        
        public Integer Posicion() { return posicion; }
        public Handle(Integer posicion){
            this.posicion = posicion; 
        }
        public void Actualizar(Integer NuevaPosicion) {
            posicion = NuevaPosicion;
        }
    }

    public class Tupla {
        private T valor;
        private Handle handle;

        public Tupla(T valor, Handle handle){
            this.valor = valor;
            this.handle = handle;
        }
        public T obtenerValor() {return valor;}
        public Handle obtenerHandle() {return handle;}

    }
    
    public HeapConHandles(Comparator<T> nuevoComparador){
        ArregloHeap = new ArrayList<Tupla>(0);
        comparador = nuevoComparador;
    }
    //El constructor. Toma como argumento el comparador a usar.

    public ArrayList<Tupla> ArregloHeap( ) { return ArregloHeap; }
    // Devuelve el arreglo de Handles. lo voy a usar en BestEffort.


    public void Agregar (T elemento){ 
        Handle handle = new Handle(ArregloHeap.size()); // O(1)
        Tupla t = new Tupla(elemento, handle); // O(1)
        ArregloHeap.add(t); // O(1)
        SiftUp(ArregloHeap.size() - 1); // O(Log(|ArregloHeap|)) ver su definicion abajo
    } // O(Log|ArregloHeap|)
    //Pasa el elemento del input a un Handle, lo añade al final del arreglo y lo acomoda con SiftUp.

    private Boolean estaDesacomodado(Integer indice) {
        return comparador.compare(ArregloHeap.get(indice).valor , ((ArregloHeap.get((indice - 1) / 2).valor))) > 0;
    }
    // Si mi valor es mayor al de mi padre.

    public void SiftUp (Integer indice){
        if(indice != 0) {
            if (estaDesacomodado(indice)) {
                Tupla Hijo = ArregloHeap.get(indice); // O(1)
                Tupla Padre = ArregloHeap.get((indice - 1) / 2); // O(1)
                Hijo.handle.Actualizar((indice - 1) / 2); // O(1)
                Padre.handle.Actualizar(indice); // O(1)
                // Padre e Hijo intercambian de atributo posicion.
                ArregloHeap.set(indice, Padre); // O(1)
                ArregloHeap.set((indice - 1) / 2, Hijo); // O(1)
                // Padre e Hijo intercambian de posicion en el arreglo.
                SiftUp((indice - 1) / 2); 
                // Recursion por si hay que seguir acomodando. 
            }
        }
    } // O(Log(|ArregloHeap|)) ya que casi todas las operaciones son O(1), menos el llamado recursivo, que 
      // en el peor caso recorre desde un nodo en el ultimo nivel hasta la raiz. Es decir, el peor caso es 
      // O(altura del heap), donde la altura es logaritmica con respecto a la cantidad de elementos, ya que es un arbol
      // binario balanceado.
    
    public T Eliminar(Integer indice){ 
        // Elimina y devuelve el elemento de posicion "indice".
        T valorAEliminar = ArregloHeap.get(indice).valor; // O(1)
        Tupla ultimoElemento = ArregloHeap.get(ArregloHeap.size() - 1); // O(1) 
        ultimoElemento.handle.Actualizar(indice); // O(1)
        // Copio el ultimo a la posicion del elemento que quiero eliminar.
        ArregloHeap.set(indice, ultimoElemento); // O(1)
        // Copio el ultimo a la posicion del elemento que quiero eliminar.
        ArregloHeap.remove(ArregloHeap.size() - 1); // O(1)
        // Saco el ultimo elemento
        SiftDown(indice);
        // Acomodo el elemento que cambie de posicion.
        return valorAEliminar;
    }
    
    private Boolean TieneHijoDerecho(Integer indice) {
        return indice * 2 + 2 < ArregloHeap.size();
    }

    private Boolean TieneHijoIzquierdo(Integer indice) {
        return indice * 2 + 1 < ArregloHeap.size();
    }
    
    private Boolean HijoDerechoMayorAlIzquierdo (Integer indice) {
        return comparador.compare(ArregloHeap.get(indice * 2 + 2).valor , (ArregloHeap.get(indice * 2 + 1).valor)) > 0;
    }

    private Boolean HijoDerechoMayorAlActual (Integer indice) {
    return comparador.compare(ArregloHeap.get(indice * 2 + 2).valor, (ArregloHeap.get(indice).valor)) > 0; }

    private Boolean HijoIzquierdoMayorAlActual (Integer indice) {
    return comparador.compare( ArregloHeap.get(indice * 2 + 1).valor , (ArregloHeap.get(indice).valor)) > 0; }

    public void SiftDown(Integer indice){ 
        if (TieneHijoDerecho(indice) && HijoDerechoMayorAlIzquierdo(indice) && HijoDerechoMayorAlActual(indice)) {
            Tupla Padre = ArregloHeap.get(indice);
            Tupla Hijo = ArregloHeap.get(indice * 2 + 2);
            Padre.handle.Actualizar(indice * 2 + 2);
            Hijo.handle.Actualizar(indice);
            ArregloHeap.set(indice, Hijo);
            ArregloHeap.set(indice * 2 + 2, Padre);
            SiftDown(indice * 2 + 2);
        }
        else if (TieneHijoIzquierdo(indice) && HijoIzquierdoMayorAlActual(indice)) {
            Tupla Padre = ArregloHeap.get(indice);
            Tupla Hijo = ArregloHeap.get(indice * 2 + 1);
            Padre.handle.Actualizar(indice * 2 + 1);
            Hijo.handle.Actualizar(indice);
            ArregloHeap.set(indice, Hijo);
            ArregloHeap.set(indice * 2 + 1, Padre);
            SiftDown(indice * 2 + 1);
        }
    }

    public int Tamaño(){
        return ArregloHeap.size();
    }

    public T Raiz(){
        return ArregloHeap.get(0).valor;
    }
    
    public Tupla crearTupla(T valor) {
        Handle handle = new Handle(ArregloHeap.size()); // O(1) es solo una asignacion a un atributo
        Tupla t = new Tupla(valor, handle); // O(1) dos asignaciones para los dos atributos
        return t;
    } // O(1)

    public void ArrayATuplas(T[] valores){
        for(T valor : valores){ // O(|valores|) (el cuerpo es O(1) y se repite |valores| veces.)
            Tupla t = crearTupla(valor); // O(1) ver su definicion mas arriba
            ArregloHeap.add(t); // O(1)
        }
    } // O(|valores)

    public void Heapify(T[] valores){
        ArregloHeap.clear(); // O(1)
        ArrayATuplas(valores); // O(|valores|) ver su definicion arriba.
        for(int i = ArregloHeap.size() - 1; i > -1; i--){ // O(|valores|) por ser el algoritmo de Floyd.
            SiftDown(i);
        }
    } // O(|valores|). La justificacion de porque el algoritmo de FLoyd es bastante extensa, pero la idea es que el 
      // SiftDown() para el ultimo nivel del arbol no hace ninguna operacion, para el anteultimo tiene peor caso un solo swap,
      // y asi va subiendo hasta llegar a la raiz donde es peor caso Log(n). Sumando todos estos casos da una complejidad O(n).
}