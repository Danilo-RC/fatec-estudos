def somar(x, y):
    return x + y

def subtrair(x, y):
    return x - y

def divisao(x, y):
    try:
        return x / y
    except ZeroDivisionError:
        return "Erro (Não é possível dividir por zero)"

def multiplicacao(x, y):
    return x * y

try:
    n1 = float(input("N1: "))
    n2 = float(input("N2: "))

    op = int(input("\n1 - Soma\n2 - Subtração\n3 - Divisão\n4 - Multiplicação\nOpção: "))

    if op == 1:
        print(f"A soma é: {somar(n1, n2)}")
    elif op == 2:
        print(f"A subtração é: {subtrair(n1, n2)}")
    elif op == 3: 
        print(f"A divisão é: {divisao(n1, n2)}")
    elif op == 4:
        print(f"A multiplicação é: {multiplicacao(n1, n2)}")
    else:
        print("Opção Inválida")

except ValueError:
    print("Erro: digite apenas números.")