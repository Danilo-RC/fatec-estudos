while True:
    idade = int(input("Digite a idade do nadador\nobs: Digite 0 para Sair\n"))
    if idade == 0:
        break
    elif idade <=4:
        print("Idade inválida ou muito baixa para participar")
    elif idade <=7:
        print("Infantil A")
    elif idade <=10:
        print("Infantil B")
    elif idade <=13:
        print("Juvenil  A")
    elif idade <=17:
        print("Juvenil B")
    else:
        print("Adulto")