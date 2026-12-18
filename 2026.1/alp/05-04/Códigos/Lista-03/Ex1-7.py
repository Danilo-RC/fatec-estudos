# Auxiliar no controle de qualidade de uma fábrica de pisos a "PisosOtimos", imprimindo os número das peças reprovadas, bem como o total de peças aprovadas e reprovadas no final do dia. Considere que a fábrica tem uma linha de produção capaz de produzir 800 peças por dia e para controlar a qualidade deve-se cadastrar o número da peça e o seu estado (aprovado ou reprovado).

total_aprovados = 0
total_reprovados = 0
for i in range(800):
    numero = int(input("Digite o número da peça: "))
    estado = input("Digite o estado da peça (aprovado/reprovado): ")
    if estado == "aprovado":
        total_aprovados += 1
    else:
        total_reprovados += 1
print(f"Total de peças aprovadas: {total_aprovados}")
print(f"Total de peças reprovadas: {total_reprovados}")
