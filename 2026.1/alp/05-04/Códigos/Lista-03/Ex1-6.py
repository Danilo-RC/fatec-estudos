# Ler um número inteiro e positivo e apresentar o seu fatorial(exemplo: o fatorial de 5! = 1*2*3*4*5 = 120).

Num = int(input("Digite um número inteiro e positivo: "))
fatorial = 1
for i in range(Num):
    while Num != 1:
        Num -1
        fatorial *=i
print(f"O fatorial de {Num} é: {fatorial}")