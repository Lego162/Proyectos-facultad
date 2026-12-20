import sys


# aca es una funcion que toma la lista de superiores "p", y un nodo i
# va yendo de superior a superior, hasta que llega a una raiz q es el que tiene -1 en p
# tonces te devuelve la profundidad de eese nodo.

def ObtenerProfundidad(p, i):
    #nivel 1 x default
    nivel = 1

    #vamos sumando niveles hasta llegar a la raiz (p -1)
    while p[i] != -1:
        i = p[i] #vamos hasta el padre
        nivel += 1 #sumamos nivel
    return nivel 

#Ahora la funcion que compara y devuelve al caminito mas largo
def esquema(p,n):
    respuesta = 0
    for i in range(1, n + 1):
        profundidad = ObtenerProfundidad(p, i)
        respuesta = max(respuesta, profundidad) #busco el max
    return respuesta

#ahora el main de manubrio
def main():

    #leemos el input
    data = sys.stdin.read().split()

    #el n, el primer numero casteado a int x si viene en string
    n = int(data[0])

    #incializamos p de manubrio, n + 1 lugares ya vamos a ver porque
    p = [0] * (n + 1)  

    for i in range(1, n + 1): #el range es 1,2,...,n
        p[i] = int(data[i]) #por esto los n +1 lugares y la primera en 0. 
        #directamente te queda en p i el padre del nodo i. mas faicl porque os nodos estan numerados asi
    
    print(esquema(p,n))

main()


