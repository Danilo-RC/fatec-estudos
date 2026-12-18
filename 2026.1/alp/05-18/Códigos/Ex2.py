n = int(input("informe a quantidade de termos que deseja imprimir: "))
a = 1
b = 1
cont = 0
while cont < n:
    print(a, end = " ")
    a = b
    b = a + b
    cont = cont + 1