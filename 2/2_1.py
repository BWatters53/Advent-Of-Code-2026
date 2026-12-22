def readFile(path):
    file = open(path, "r")
    
    data = file.read()[:-1]

    #data = "roygbv"
    file.close()

    return data

def determineDistance():
    data = readFile("2.txt")
    currentPos = "r"
    movemap = ["r", "o", "y", "g", "b", "v"]
    moveSize = 0
    totalDistance = 0

    for move in data:
        print(move)
        moveSize = (movemap.index(move) - movemap.index(currentPos) + 6) % 6
        if moveSize == 0:
            moveSize = 6

        print(moveSize)
        totalDistance += moveSize
        currentPos = move

    return totalDistance
        

print(determineDistance())