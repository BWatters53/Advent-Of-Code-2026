def readFile(path):
    file = open(path, "r")
    
    data = file.read()[:-1]
    #data = "roygbvroygbvroygbv"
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
    totalDistance = 0
    movemap = ["r", "o", "y", "g", "b", "v"]
    visited = ["r"]
    currentPos = "r"
    nextPos = ""
    nextBestDistance = 0

    if "r" in data:
        totalDistance += 6

    for i in range (len(data)):
        #print(currentPos)
        numMoves = data[currentPos]
        nextBestDistance = 0
        for move in movemap:
            if move in data and move not in visited:
                #print(currentPos, move, (movemap.index(move) - movemap.index(currentPos)))
                temp = (movemap.index(move) - movemap.index(currentPos) + 6) % 6
                if temp > nextBestDistance:
                    nextBestDistance = temp
                    nextPos = move
                    #print(move, temp)
        currentPos = nextPos
        visited.append(currentPos)
        

        miniTotal = ( (numMoves-1) * 6 ) + nextBestDistance
        #print(miniTotal)
        totalDistance += ( (numMoves-1) * 6 ) + nextBestDistance

    return totalDistance
        

print(determineDistance())