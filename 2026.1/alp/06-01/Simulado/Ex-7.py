# 7) Uma empresa decidiu fazer um recrutamento para preencher algumas vagas. Os candidatos serão cadastradors por computador. Faça um algoritmo para: (2,0 pt)

# ler RG, CPF, telefone, idade, sexo e experiência profissional (SIM / NÃO) dos candidatos;
# mostrar a idade média dos candidatos;
# mostrar o número total de candidatos e de candidatas cadastrados;

candidatos = []
while True:
    rg = int(input("Inserir RG: "))
    cpf = int(input("Inserir CPF: "))
    tlfn = int(input("Inserir Telefone: "))
    idade = int(input("Inserir Idade: "))
    sexoescolha = int(input("Inserir Sexo\nHomem: 1\nMulher: 2\n"))
    if sexoescolha == 1:
        sexo = True
    elif sexoescolha == 2:
        sexo = False
    else:
        sexo = "N/A"
    profescolha = int(input("Possui experiência profissional?\nSim: 1\nNão: 2\n"))
    if profescolha == 1:
        prof = True
    elif sexoescolha == 2:
        profescolha = False
    else:
        prof = "N/A"
    candidato = {
        "rg": rg,
        "cpf": cpf,
        "telefone": tlfn,
        "idade": idade,
        "sexo": sexo,
        "prof": prof
    }
    candidatos.append(candidato)
    sn = input("Deseja cadastrar mais? (s/n)\n")
    if sn != "s":
        break
    
media = sum(candidato["idade"] for candidato in candidatos) / len(candidatos)
print(f"Média das idades: {media}")
print(f"Candidatos: {sum(candidato["sexo"] for candidato in candidatos)}")
print(f"Candidatas: {sum(not candidato["sexo"] for candidato in candidatos)}")