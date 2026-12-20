import sys
from collections import deque


#p rimero construimos el digrafo con las 26 letras del alfabeto
#dps lo vamos llenanod con los arcos q correspondan
#donde 1 --> 2 es que la letra 1 tendria q aparecer antes q la 2 en el alfabeto nuevo

#un buen orden es si este grafo no tiene ciclos. esto lo chequeamos a lo ultimo en el main con una prop q esta en las dapos


def construir_digrafo(apellidos):
    
    adj = [[] for _ in range(26)] #la lista de adyacencias (lista de listas), voy a estar returneando esto. 
    # cada posicion es una letra y sOLO hay letras minusuclas (consigna)

    existe_arco = [[False] * 26 for _ in range(26)] #una variable local para no agregar dos veces un mismo arco

    for i in range(len(apellidos) - 1): #el ultimo no tengo con que compararlo, voy hasta len -1

        p1 = apellidos[i] #palabra 1
        p2 = apellidos[i + 1] #palabra 2
        largo = min(len(p1), len(p2))   #basicamente el maximo de iteraciones

        difieren = False    #lo uso dsp por el tema de los prefijos

        for j in range(largo):      #esto es recorrer la palabra, e ir viendo hasta encontrar algo distinto y ahi crear el arco
            if p1[j] != p2[j]:      #si son distintos
                u = ord(p1[j]) - ord('a') #guardo el numero de la letra
                v = ord(p2[j]) - ord('a') #lo mismo
                if not existe_arco[u][v]:
                    existe_arco[u][v] = True    
                    adj[u].append(v)        #agrego
                difieren = True
                break       #salgo del if

        if not difieren:
            # ninguna letra difirio: una es prefijo de la otra
            if len(p1) > len(p2):
                return None  # la mas larga viene antes -> imposible

    return adj

#calcula el grado de entrada de cada nodo (devuelve una lista), la necesito para el orden topologico
def calcular_entrada(adj):
    
    entrada = [0] * 26
    for u in range(26):
        for v in adj[u]:
            entrada[v] += 1
    return entrada

#la funcion igual a como esta en las diapos 
def orden_topologico(adj):

    entrada = calcular_entrada(adj) 

    q = deque()     #cola
    for v in range(26):
        if entrada[v] == 0:
            q.append(v) #igual q en las diapos

    L = []  #lo mismo
    while q:    
        u = q.popleft()
        L.append(u) 
        for v in adj[u]:
            entrada[v] -= 1
            if entrada[v] == 0:
                q.append(v)

    return L


def main():
    data = sys.stdin.read().split()
    i = 0
    n = int(data[i]); i += 1

    apellidos = []      #los apellidos
    for _ in range(n):
        apellidos.append(data[i])
        i += 1

    adj = construir_digrafo(apellidos)

    if adj is None:     #caso prefijo dsp de la palabra, tiraba none asi q chequeo eso
        print("Impossible")
        return

    L = orden_topologico(adj)       
    if len(L) < 26:     #esto es chequear que no tiene ciclos!!! es decir chequear q el orden es bueno
        print("Impossible") 
        return

    resultado = ''.join(chr(v + ord('a')) for v in L)   #paso los numeros a caracteres
    print(resultado)
    

main()