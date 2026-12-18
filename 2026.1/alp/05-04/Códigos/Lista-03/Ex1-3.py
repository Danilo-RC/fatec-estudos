# 3. Encontrar e imprimir o menor dentre N valores lidos.

N = int(input("Quantos números você vai digitar? "))
menor = None
for i in range(N):
    numero = int(input("Digite um número: "))
    if menor is None or numero < menor:
        menor = numero
print(f"O menor número é: {menor}")
