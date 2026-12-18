#8) Simular o jogo de adivinhação: o jogador 1 escolhe um número entre 1 e 10; o jogador 2 insere números na tentativa de acertar o número escolhido pelo jogador 1. Quando ele acertar, o algoritmo deve informar que ele acertou o número escolhido pelo jogador 1 em x tentativas (quantidade de tentativas do jogador 2).

while True:
    try:
        NJ1 = int(input("Jogador 1, Digite um número entre 1 e 10: "))
        break
    except ValueError:
        print("Entrada inválida! Digite um número.")

while not (1 <= NJ1 <= 10):
    while True:
        try:
            NJ1 = int(input("Digite um número entre 1 e 10!: "))
            break
        except ValueError:
            print("Entrada inválida! Digite um número.")

print("\n" * 50)

while True:
    try:
        NJ2 = int(input("Adivinhe o número que o Jogador 1 escolheu entre 1 e 10!: "))
        break
    except ValueError:
        print("Apenas digite números.")

T = 1
while NJ2 != NJ1:
    while True:
        try:
            NJ2 = int(input("Errou! Tente novamente: "))
            break
        except ValueError:
            print("Entrada inválida! Digite um número.")
    T += 1

print(f"\nParabéns! O número era {NJ1}.\nVocê acertou em {T} tentativa(s)!")