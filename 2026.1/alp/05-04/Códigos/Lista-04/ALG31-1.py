# usando listas individuais
Resp = "Sim"
Nomes = []
Telefones = []

while Resp == "Sim":
    nome = str(input("Informe o nome: "))
    telefone = str(input("Informe o telefone: "))
    Nomes.append(nome)
    Telefones.append(telefone)
    Resp = str(input("Deseja continuar? (Sim - continua): "))
