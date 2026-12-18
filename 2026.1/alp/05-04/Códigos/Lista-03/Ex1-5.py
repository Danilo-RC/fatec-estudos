# Calcular e imprimir a média aritmética de N valores lidos.

N = int(input("Quantos números você vai digitar? "))
media = 0
for i in range(N):
    numero = int(input("Digite um número: "))
    media += numero
print(f"A média dos números é: {media / N}")
