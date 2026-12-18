# 9. Auxiliar o senhor Fernando a verificar dentre os N bois de sua fazenda, qual é o número e o peso do boi mais gordo e do boi mais magro. Cada um dos bois dessa fazenda traz preso na sua orelha um cartão contendo seu número de identificação e seu peso. O algoritmo deverá ler os dados do cartão, realizar a verificação necessária e exibir a informação de interesse do dono da Fazenda.

resp = "S"
bois = []

while resp == "S":
    n_boi = int(input("Digite o número do Boi: "))
    peso = float(input("Digite o peso do Boi (Kg): "))

    bois.append([n_boi, peso])
    resp = str(input("Deseja continuar? (S - continua): ")).strip().upper()

maior_peso = None
id_boi_gordo = None

menor_peso = None
id_boi_magro = None

for boi in bois:
    if maior_peso is None or boi[1] > maior_peso:
        maior_peso = boi[1]
        id_boi_gordo = boi[0]

    if menor_peso is None or boi[1] < menor_peso:
        menor_peso = boi[1]
        id_boi_magro = boi[0]


print(f"\nO Boi mais gordo é o de número {id_boi_gordo}, com {maior_peso} Kg")
print(f"O Boi mais magro é o de número {id_boi_magro}, com {menor_peso} Kg")
