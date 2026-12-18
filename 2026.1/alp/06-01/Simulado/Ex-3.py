# 3) Elabore um algoritmo que leia N valores numéricos e imprima no final a média aritmética deles. A leitura deve ser finalizada quando o usuário fornecer o valor 999.(2,0 pts)

valores = []

while True:
    valor = float(input("Digite um valor (obs: 999 para Sair): "))
    
    if valor == 999:
        break
    
    valores.append(valor)

if len(valores) > 0:
    media = sum(valores) / len(valores)
    print(f"Média aritmética = {media}")
else:
    print("Nenhum número válido foi digitado para calcular a média.")