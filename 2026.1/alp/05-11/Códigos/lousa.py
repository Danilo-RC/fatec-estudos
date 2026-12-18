import time
T= time.time()
#Forma 1
N=int(input("N: "))
for i in range (0,N,2):
    print (i)
#Forma 2
N = int(input("N: "))
for i in range (0,N,1):
    R = i % 2
    if R == 0:
        print(i)
print(time.time()-T)