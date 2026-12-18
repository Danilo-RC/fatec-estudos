# ALG22 – Cálculo do novo salário de um funcionário segundo um percentual de aumento

salario = float(input("Digite o Salário atual: "))
percentual = float(input("Digite o Percentual de aumento do salário: "))
salario_novo = salario + salario * percentual / 100
print(f"Este é o Salário Novo após o calculo: {salario_novo}")
