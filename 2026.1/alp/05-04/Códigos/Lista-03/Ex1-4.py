# Calcular e imprimir o somatório de N valores lidos.

N = int(input("Quantos números você vai digitar? "))
soma = 0
for i in range(N):
    numero = int(input("Digite um número: "))
    soma += numero
print(f"A soma dos números é: {soma}")
