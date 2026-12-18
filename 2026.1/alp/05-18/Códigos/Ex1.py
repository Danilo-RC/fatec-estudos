# Sequência = 1, 1, 2, 3, 5, 8, 13, 21
# 1) Quais são os 2 próximos valores dessa sequência?
# 2) Elaborar um programa em python para gerar essa sequência

a = 1
b = 1
f = int(input("Qual a posição da sequência?: "))
print(a,b,end= " ")
for i in range(f-2):
    p = a + b
    a = b
    b = p
    print(p, end= " ")