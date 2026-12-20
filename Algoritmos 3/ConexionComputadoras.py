import sys
import numpy as np

def resolver(n, xs, ys, c, k):
    
    INF = np.iinfo(np.int64).max
    d = c.copy()                          
    padre = np.full(n, -1, dtype=np.int64)  
    en_arbol = np.zeros(n, dtype=bool)

    total = 0
    routers = []
    cables = []

    for _ in range(n):
        u = int(np.argmin(d))             
        total += int(d[u])

        if padre[u] == -1:
            routers.append(u + 1)
        else:
            cables.append((int(padre[u]) + 1, u + 1))

        en_arbol[u] = True
        d[u] = INF

        
        w = (k[u] + k) * (np.abs(xs[u] - xs) + np.abs(ys[u] - ys))
        mejora = (~en_arbol) & (w < d)
        d[mejora] = w[mejora]
        padre[mejora] = u

    return total, routers, cables


def main():
    data = sys.stdin.buffer.read().split()
    n = int(data[0])

    xs = np.empty(n, dtype=np.int64)
    ys = np.empty(n, dtype=np.int64)
    pos = 1
    for i in range(n):
        xs[i] = int(data[pos])
        ys[i] = int(data[pos + 1])
        pos += 2
    c = np.array(list(map(int, data[pos:pos + n])), dtype=np.int64)
    pos += n
    k = np.array(list(map(int, data[pos:pos + n])), dtype=np.int64)

    total, routers, cables = resolver(n, xs, ys, c, k)

    out = [str(total), str(len(routers)), " ".join(map(str, routers)), str(len(cables))]
    for a, b in cables:
        out.append(f"{a} {b}")
    sys.stdout.write("\n".join(out) + "\n")


if __name__ == "__main__":
    main()
