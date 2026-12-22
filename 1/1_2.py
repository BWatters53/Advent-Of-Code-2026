from numpy import inf

def readFile(path):
    data = []
    file = open(path, "r")
    
    for line in file.readlines():
        data.append(int(line))

    return data

def mult(lst):
    total = 1
    for item in lst:
        total *= item
    return total

def findAnswer():
    data = readFile("1.txt")
    numCounts = dict()

    topThreeKeys = [0,0,0]
    topThreeValues = [inf,inf,inf]

    for entry in data:
        try:
            numCounts[entry] += 1
        except KeyError:
            numCounts[entry] = 1

    
    for key, value in numCounts.items():
        for i in range(3):
            if value < topThreeValues[i]:
                for j in range(2, i, -1):
                    topThreeValues[j] = topThreeValues[j-1]
                    topThreeKeys[j] = topThreeKeys[j-1]
                    
                topThreeValues[i] = value
                topThreeKeys[i] = key
                #print(topThreeValues)
                #print(topThreeKeys)
                break

    return mult(topThreeKeys)
                    
    

print(findAnswer())
