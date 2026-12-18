# 2. Determinar e imprimir o maior número em N números diferentes dados.

N = int(input("Quantos números você vai digitar? "))
maior = None
for i in range(N):
    numero = int(input("Digite um número: "))
    if maior is None or numero > maior:
        maior = numero
print(f"O maior número é: {maior}")
