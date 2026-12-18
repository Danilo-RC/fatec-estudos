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
    x = int(input("Base: "))
    y = int(input("Expoente: "))
    print(f"{x} elevado a {y} = {x ** y}")
    R = input("Continuar? (S/N): ")