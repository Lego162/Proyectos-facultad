import sys
from collections import deque

# recibe la cantidad de nodos y una lista de aristas (x, y) (dsp la amro)
#  devuelve la lista de adyacencia adj

def construir_adj(n, aristas):
    adj = [] #lista vacia
    for _ in range(n + 1):
        adj.append([]) #lsita de listas
    for x, y in aristas:
        adj[x].append(y)    #agrego las adyacencias de x e y
        adj[y].append(x)
    return adj


#esto es bfs bastante de manual como esta en las diapos,
#solo q las distancias no me importan, me quedo con los padres
def bfs_padres(n, aristas):

    adj = construir_adj(n, aristas)   #construimos la adj

    padres = [0] * (n + 1) #l
    visitado = [False] * (n + 1)

    q = deque()
    q.append(1)
    visitado[1] = True
    padres[1] = -1  # la raiz no tiene padre

    while q:
        u = q.popleft() #saco de izq
        for v in adj[u]:
            if not visitado[v]:
                visitado[v] = True #lo marco
                padres[v] = u 
                q.append(v)

    return padres


def es_bfs_valido(n, padre, recorrido):
    if recorrido[0] != 1:   #condicion pedorra q necesito
        return False
    hijos = []
    for _ in range(n + 1):
            hijos.append([])  #creo la lista de listas
    for v in range(2, n + 1):
        hijos[padre[v]].append(v)   #la lleno en O(n) 

    MeMovi = 1 #lo que me movi... #ComputerScience
    for u in recorrido:
        k = len(hijos[u]) #cant de hijos 
        for j in range(MeMovi, MeMovi + k):
            if j >= n or padre[recorrido[j]] != u: #Basicamente chequeo que los hijos sean efectivamente hijos
                return False
        MeMovi += k

    return True


def main():
    data = sys.stdin.read().split()
    i = 0
    n = int(data[i]); i += 1

    aristas = []
    for _ in range(n - 1): #iteramos sobre la cant de NODOS. para no llegar al final donde esta la lista de recorrido
        x = int(data[i]); i += 1
        y = int(data[i]); i += 1
        aristas.append((x, y))

    recorrido = [int(data[i + j]) for j in range(n)]

    padre = bfs_padres(n, aristas)   # <-- le pasamos las aristas, no "adj"

    if es_bfs_valido(n, padre, recorrido):
        print("Yes")
    else:
        print("No")


if __name__ == "__main__":
    main()