# Ler um número inteiro e positivo e apresentar o seu fatorial(exemplo: o fatorial de 5! = 1*2*3*4*5 = 120).

import math

# --- FUNÇÕES DEFINIDAS ---

def fatorial_iterativo_decrescente(n):
    """Calcula o fatorial multiplicando de n até 1."""
    f = 1
    for i in range(n, 0, -1):
        f *= i
    return f

def fatorial_recursivo(n):
    """Calcula o fatorial usando recursividade (a função chama ela mesma)."""
    if n == 0 or n == 1:
        return 1
    else:
        return n * fatorial_recursivo(n - 1)

# --- EXECUÇÃO DOS MÉTODOS ---

num = int(input("Digite um número inteiro e positivo: "))

# 1. Método com Biblioteca Nativa
print(f"\n[Math] O fatorial de {num} é: {math.factorial(num)}")

# 2. Método Iterativo (For Crescente)
fatorial_for = 1
for i in range(1, num + 1):
    fatorial_for *= i
print(f"[For Crescente] O fatorial de {num} é: {fatorial_for}")

# 3. Método Iterativo (For Decrescente via Função)
res_funcao = fatorial_iterativo_decrescente(num)
print(f"[Função Iterativa] O fatorial de {num} é: {res_funcao}")

# 4. Método Recursivo
res_recursivo = fatorial_recursivo(num)
print(f"[Recursividade] O fatorial de {num} é: {res_recursivo}")

# 5. Método com Loop While
f_while = 1
contador = 1
while contador <= num:
    f_while *= contador
    contador += 1
print(f"[While] O fatorial de {num} é: {f_while}")

# 6. Método While Decrescente (Correção do seu Método 3)
f_decrescente = 1
temp_num = num
while temp_num > 1:
    f_decrescente *= temp_num
    temp_num -= 1
print(f"[While Decrescente] O fatorial de {num} é: {f_decrescente}")