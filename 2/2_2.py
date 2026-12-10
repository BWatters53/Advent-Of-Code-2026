def readFile(path):
    file = open(path, "r")
    
    data = file.read()[:-1]
    data = "groovyyoyo"
    file.close()

    dataDict = dict()
    for move in data:
        try:
            dataDict[move] += 1
        except KeyError:
            dataDict[move] = 1
        
    return dataDict

def determineDistance():
    data = readFile("2.txt")
    totalDistance = 1
    movemap = ["r", "o", "y", "g", "b", "v"]
    currentPos = "r"
    nextBestDistance = 0

    for i in range (len(data)):
        numMoves = data[currentPos]
        #print(currentPos)
        #for i in range(movemap.index(currentPos)-1, movemap.index(currentPos), -1):
        for i in range(1,6):
            j = movemap.index(currentPos) - i
            try:
                if data[movemap[i]] > 0 and movemap[i] != "r":
                    print("ok")
                    nextBestDistance = (movemap.index(movemap[i]) - movemap.index(currentPos) + 6) % 6
                    currentPos = movemap[i]
                    movemap[i] = "t"
                    break
            except KeyError:
                continue
        totalDistance += ( (numMoves-1) * 6 ) + nextBestDistance

    return totalDistance
        

print(determineDistance())