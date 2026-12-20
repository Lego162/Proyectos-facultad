package aed;
import java.util.Comparator;
import java.util.ArrayList;
import aed.HeapConHandles.Handle;
import aed.HeapConHandles.Tupla;

public class BestEffort {

    public class Nodo {
        Traslado traslado;
        Handle handleRedituables ;
        Handle handleAntiguos ;
        // Un Nodo que tiene al traslado en si, y sus posiciones en ambos heaps.

        public Nodo(Traslado Traslado , Handle HandleRed , Handle HandleAnt) {
            traslado = Traslado;
            handleRedituables = HandleRed;
            handleAntiguos = HandleAnt;
            }
        // Constructor del Nodo. IMPORTANTE que pase el handle por referencia, no copia.            
        }

    
    private Ciudad[] ciudades;
    private HeapConHandles<Nodo> heapTrasladosRedituables;
    private HeapConHandles<Nodo> heapTrasladosAntiguos;
    private HeapConHandles<Ciudad> heapCiudadesSuperavit;
    private Ciudad ciudadConMayorGanancia;
    private Ciudad ciudadConMayorPerdida;
    private ArrayList<Integer> ciudadesMayorGanacia;
    private ArrayList<Integer> ciudadesMayorPerdida;
    private int gananciaTotal = 0;
    private int cantTrasladosDespachados = 0;

    
    public Nodo[] ArrayANodos (Traslado[] traslados) {
        Integer i = 0; // O(1)
        Nodo[] res = new Nodo[traslados.length]; // O(|T|)
        while ( i < traslados.length) { // O(|T|) (el cuerpo del ciclo es O(1), repetido |T| veces)
            Nodo nodo = new Nodo(traslados[i] , null , null); // O(1)
            res[i] = nodo; // O(1)
            i++; // O(1)
        }
        return res; 
    } // O(|T|) + O(|T|) = O(|T|)

    

    public void Vincular(HeapConHandles<Nodo> HeapRed , HeapConHandles<Nodo> HeapAnt) {
        Integer i = 0; // O(1)
        while ( i < HeapRed.ArregloHeap().size()) {  // O(|HeapRed.ArregloHeap()|) ya que el cuerpo es O(1) y se repite
            // |HeapRed.ArregloHeap()| veces.
            HeapRed.ArregloHeap().get(i).obtenerValor().handleRedituables = HeapRed.ArregloHeap().get(i).obtenerHandle();
             // O(1): .ArregloHeap() solo accede a un atributo; el .get(i) de un ArrayList es O(1);
             // .obtenerValor() solo accede a un atributo; .handleRedituables es un atributo;
             // .obtenerHandle() accede a un atributo. Todas las operaciones son O(1).
            HeapAnt.ArregloHeap().get(i).obtenerValor().handleAntiguos = HeapAnt.ArregloHeap().get(i).obtenerHandle();
             // O(1)
            // Voy al arreglo del heap, pido el nodo "i", y al atributo "handle de Redituables" le paso por referencia 
            // el handle que utiliza el heap internamente. Viseversa para handleAntiguos. 
            // La clave es que ambos heaps comparten nodos.

            i++;
        } // O(|HeapRed.ArregloHeap()|) 
    }
    

    public BestEffort(int cantCiudades, Traslado[] traslados){
        heapTrasladosRedituables = new HeapConHandles<>(new RedituabilidadComparator()); // O(1)
        heapTrasladosAntiguos = new HeapConHandles<>(new AntiguedadComparator()); // O(1)
        heapCiudadesSuperavit = new HeapConHandles<>(new SuperavitComparator()); // O(1) 
        // Inicializo los heaps con los comparadores que corresponden. son O(1) porque solo se asigna un comparador a usar.
        Nodo[] Nodos = ArrayANodos(traslados); // O(|T|) (ver su definicion mas arriba)
        // Paso los traslados a nodos.
        heapTrasladosAntiguos.ArrayATuplas(Nodos); // O(|Nodos|) = O(|T|) (ver su definicion en HeapConHandles)
        heapTrasladosRedituables.ArrayATuplas(Nodos); // O(|Nodos|) = // O(|T|)
        // Los heaps ahora tienen en sus arrayLists listas de Nodos 
        // IMPORTANTE: los nodos estan en el mismo orden que estaban en el input "traslados" , en AMBOS heaps.
        Vincular(heapTrasladosAntiguos , heapTrasladosRedituables); // O(|heapTrasladosAntiguos.ArregloHeap()|) =
        // O(|T|) Porque este heap tiene |T| elementos. Ver tambien la definicion del metodo.

        for(int i = 0; i < cantCiudades; i++){ // O(|C|) ya que el cuerpo del ciclo es O(1) y se repite |C| veces.
            Ciudad ciudad = new Ciudad(i); // O(1) asigno un solo atributo.
            ciudades[i] = ciudad; // O(1)
        }

        heapCiudadesSuperavit.Heapify(ciudades); // O(|C|)

    }// O(1) + O(|T|) + O(|C|) = O(|T| + |C|)

    public void registrarTraslados(Traslado[] traslados){
        Nodo[] Nodos = ArrayANodos(traslados); // O(|traslados|) ver su definicion mas arriba
        //Transformo el array de traslados a array de nodos
        for(Nodo nodo : Nodos){ // O(|traslados|.log(|T|)) ya que el ciclo es O(log(|T|)) y
            // se repite |traslados| cantidad de veces.

            Tupla tuplaAnt = heapTrasladosAntiguos.crearTupla(nodo); // O(1) ver su definicion en HeapConHandles.
            Tupla tuplaRed = heapTrasladosRedituables.crearTupla(nodo); // O(1)
            // Creo tuplas con sus handles
        
            nodo.handleAntiguos = tuplaAnt.obtenerHandle(); // O(1) asignacion y obtener un atributo
            nodo.handleRedituables = tuplaRed.obtenerHandle(); // O(1)
            // Le paso los handles por referencia al nodo

            heapTrasladosAntiguos.Agregar(nodo); // O(log|ArregloHeap|) = O(log|T|)
            heapTrasladosRedituables.Agregar(nodo); // O(log|T|)
            // Lo agrego a ambos heaps.

        }
    } // O(|traslados|) + O(|traslados|.log(|T|)) = O(|traslados|.log(|T|))

    public int[] despacharMasRedituables(int n){
        ArrayList<Integer> masRedituables = new ArrayList<Integer>(); // O(1)
        if(heapTrasladosRedituables.Tamaño() < n){
            for(int i = 0; i < heapTrasladosRedituables.Tamaño(); i++){
                Nodo nodo = heapTrasladosRedituables.Eliminar(0);
                masRedituables.add(nodo.traslado.obtenerId());
                heapTrasladosAntiguos.Eliminar(nodo.handleAntiguos.Posicion());
                modificarEstadisticas(nodo);
            }
        } else {
            for(int i = 0; i < n; i++){
                Nodo nodo = heapTrasladosRedituables.Eliminar(0);
                masRedituables.add(nodo.traslado.obtenerId());
                heapTrasladosAntiguos.Eliminar(nodo.handleAntiguos.Posicion());

                modificarEstadisticas(nodo);
            }
        }
        
        int[] res = new int[masRedituables.size()];
        for(int i = 0; i < masRedituables.size(); i++){
            int elem = masRedituables.get(i);
            res[i] = elem;
        }
        return res;
    }

    public int[] despacharMasAntiguos(int n){
        ArrayList<Integer> masAntiguos = new ArrayList<Integer>();
        if(heapTrasladosAntiguos.Tamaño() < n){
            for(int i = 0; i < heapTrasladosAntiguos.Tamaño(); i++){
                Nodo nodo = heapTrasladosAntiguos.Eliminar(0);
                gananciaTotal += nodo.traslado.obtenerGananciaNeta();
                masAntiguos.add(nodo.traslado.obtenerId());
                heapTrasladosAntiguos.Eliminar(nodo.handleAntiguos.Posicion());

                modificarEstadisticas(nodo);
            }
            cantTrasladosDespachados += heapTrasladosAntiguos.Tamaño();
        } else {
            for(int i = 0; i < n; i++){
                Nodo nodo = heapTrasladosAntiguos.Eliminar(0);
                gananciaTotal += nodo.traslado.obtenerGananciaNeta();
                masAntiguos.add(nodo.traslado.obtenerId());
                heapTrasladosAntiguos.Eliminar(nodo.handleAntiguos.Posicion());

                modificarEstadisticas(nodo);
            }
            cantTrasladosDespachados += n;
        }
        
        int[] res = new int[masAntiguos.size()];
        for(int i = 0; i < masAntiguos.size(); i++){
            int elem = masAntiguos.get(i);
            res[i] = elem;
        }
        return res;
    }

    private void modificarEstadisticas(Nodo n){
        //Modofico la ganancia de la ciudad de origen
        Ciudad ciudadGanancia = ciudades[n.traslado.obtenerOrigen()];
        ciudadGanancia.modificarGanancia(n.traslado.obtenerGananciaNeta());
        ciudades[n.traslado.obtenerOrigen()].modificarGanancia(gananciaTotal);

        if(ciudadesMayorGanacia.size() == 0){
            ciudadesMayorGanacia.add(ciudadGanancia.id());
            ciudadConMayorGanancia = ciudadGanancia;
        } else if(ciudadConMayorGanancia.ganancia() == ciudadGanancia.ganancia()){
            ciudadesMayorGanacia.add(ciudadGanancia.id());
        } else if(ciudadConMayorGanancia.ganancia() < ciudadGanancia.ganancia()){
            ciudadesMayorGanacia.clear();
            ciudadesMayorGanacia.add(ciudadGanancia.id());
            ciudadConMayorGanancia = ciudadGanancia;
        }

        //Modifico la perdida de la ciudad destino
        Ciudad ciudadPerdida = ciudades[n.traslado.obtenerDestino()];
        ciudadPerdida.modificarGanancia(n.traslado.obtenerGananciaNeta());
        ciudades[n.traslado.obtenerDestino()].modificarPerdida(gananciaTotal);

        if(ciudadesMayorPerdida.size() == 0){
            ciudadesMayorPerdida.add(ciudadGanancia.id());
            ciudadConMayorPerdida = ciudadGanancia;
        } else if(ciudadConMayorPerdida.perdida() == ciudadGanancia.perdida()){
            ciudadesMayorPerdida.add(ciudadGanancia.id());
        } else if(ciudadConMayorPerdida.perdida() < ciudadGanancia.perdida()){
            ciudadesMayorPerdida.clear();
            ciudadesMayorPerdida.add(ciudadGanancia.id());
            ciudadConMayorPerdida = ciudadGanancia;
        }
    }

    public int ciudadConMayorSuperavit(){
        return heapCiudadesSuperavit.Raiz().id();
    }

    public ArrayList<Integer> ciudadesConMayorGanancia(){
        return ciudadesMayorGanacia;
    }

    public ArrayList<Integer> ciudadesConMayorPerdida(){
        return ciudadesMayorPerdida;
    }

    public int gananciaPromedioPorTraslado(){
        return gananciaTotal / cantTrasladosDespachados;
    }
    
}