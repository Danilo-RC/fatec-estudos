# ALG33 – Algoritmo que imprime os números de 1 a 9 utilizando as 3 estruturas de repetição

print("=== VERSÃO 1 - WHILE ===")
N = 1
while N <= 9:
    print(N)
    N = N + 1

print("\n=== VERSÃO 2 - FOR ===")
for N in range(1, 10, 1):
    print(N)

print("\n=== VERSÃO 3 - DO-WHILE (simulado em Python) ===")
N = 1
while True:
    print(N)
    N = N + 1
    if N > 9:
        break
