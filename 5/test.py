
for i in range(10):
    print(str(i)+": ")
    x = 0
    x = x+i
    for j in range(5):
        print("    "+str(j)+": ")
        x = x+j
        for k in range(2):
            print("    "+str(x)+" = "+str(x)+" + "+str(k))