# ALG26 – Cálculo da média aritmética de duas notas, mostrando a média e mensagem “Aprovado”, “Reprovado” ou “Exame” (M >= 5 Aprovação; M >=3 Exame) .

P1 = float(input("Digite P1:"))
P2 = float(input("Digite P2:"))
M = (P1 + P2) / 2
print("a média é", M)
if M >= 5:
    print(" Aprovado")
elif M >= 3:
    print("Exame")
else:
    print("Reprovado")
