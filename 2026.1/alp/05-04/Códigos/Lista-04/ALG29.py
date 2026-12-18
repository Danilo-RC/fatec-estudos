# ALG29 – Algoritmo elaborado com estrutura ESCOLHA/CASO que lê um número e imprime o dia da semana correspondente

Dia = int(input("Informe um número de 1 a 7: "))
match Dia:
    case 1:
        print("Domingo")
    case 2:
        print("segunda")
    case 3:
        print("Terça")
    case 4:
        print("Quarta")
    case 5:
        print("Quinta")
    case 6:
        print("Sexta")
    case 7:
        print("sábado")
    case _:
        print("Número inválido")
