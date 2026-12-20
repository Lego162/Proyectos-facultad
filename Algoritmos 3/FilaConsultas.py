import sys






def fila_de_consultas(t):
    t = sorted(t)
    suma = 0   
    alumnos = 0   

    for x in t:
        if suma <= x:      
            alumnos += 1
            suma += x
        

    return alumnos


def main():
    data = sys.stdin.buffer.read().split()
    n = int(data[0])
    t = list(map(int, data[1:1 + n]))
    print(fila_de_consultas(t))


if __name__ == "__main__":
    main()
