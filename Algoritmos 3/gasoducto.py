
import sys

INF = 10**18

def gasoducto(n, a, b, s):
    f1, f2 = b, INF  
    for i in range(n - 1, -1, -1):
        if s[i] == '1':
        
            g1 = INF
            g2 = 2 * b + a + f2
        else:
            g1 = b + min(a + f1, 2 * a + f2)       
            g2 = 2 * b + min(a + f2, 2 * a + f1)      
        f1, f2 = g1, g2
    return f1  


def main():
    data = sys.stdin.read().split()
    t = int(data[0])
    pos = 1
    salida = []
    for _ in range(t):
        n, a, b = int(data[pos]), int(data[pos + 1]), int(data[pos + 2])
        s = data[pos + 3]
        pos += 4
        salida.append(gasoducto(n, a, b, s))
    print("\n".join(map(str, salida)))


if __name__ == "__main__":
    main()
