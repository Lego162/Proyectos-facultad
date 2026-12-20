
D, C, G = 0, 1, 2


def vacaciones(n, a):
    
    M = [[None] * 3 for _ in range(n)]  

    def f(i, p):
        if i == n:
            return 0
        if M[i][p] is not None:  
            return M[i][p]  
        mejor = 1 + f(i + 1, D)  
        if a[i] in (1, 3) and p != C:
            mejor = min(mejor, f(i + 1, C))  
        if a[i] in (2, 3) and p != G:
            mejor = min(mejor, f(i + 1, G))  
        M[i][p] = mejor  
        return mejor

    return f(0, D)


def main():
    n = int(input())
    a = list(map(int, input().split()))
    print(vacaciones(n, a))



if __name__ == "__main__":
    main()
