# ALG25 – Cálculo da média aritmética de duas notas, mostrando a média e mensagem “Aprovado” ou “Reprovado” (M >= 5; aprovação) .

p1 = float(input("Digite a primeira nota: "))
p2 = float(input("Digite a segunda nota: "))
m = (p1 + p2) / 2
print(f"A média das notas é: {m}")
if m >= 5:
    print("Aprovado")
else:
    print("Reprovado")
