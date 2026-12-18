# usando lista dentro de lista
Resp = "Sim"
agenda = []

while Resp == "Sim":
    contato = []
    nome = str(input("Informe o nome: "))
    telefone = str(input("Informe o telefone: "))
    contato.append(nome)
    contato.append(telefone)
    # ou poderia também fazer: contato = [nome, telefone]
    agenda.append(contato)
    Resp = str(input("Deseja continuar? (Sim - continua): "))
