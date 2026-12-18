# 2) Para o pseudocódigo abaixo crie o código em Python. (1,0 pt)
#
# Programa Potencia;
# Var
#     i, Pot,X,Y: inteiro;
#     R: caractere;
# Inicio
#     R <-'S';
#     ENQUANTO R = 'S' FAÇA
#         Escreva ('Base:')
#         Leia (X);
#         Pot <- 1;
#         Escreva ('Expoente:');
#         Leia (Y);
#         Para i <- 1 ate Y com incremento de 1 faça
#             Pot <- Pot * X;
#         Fim_para;
#         Escreva (X,'elevado a', Y,'=', Pot);
#         Escreva('Continua? (S/N)');
#         Leia (R);
#     FIM_ENQUANTO;
# Fim_programa;

R = "S"
while R == "S":
    print("Base:")
    X = int(input())
    Pot = 1
    print("Expoente:")
    Y = int(input())
    for i in range(Y):
        Pot = (Pot * X)
    print(f"{X} elevado a {Y} = {Pot}")
    R = input("Continua? (S/N)")