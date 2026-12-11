def readFile(filename):
    data = []
    coordinateData = []

    file = open(filename, "r")
    for line in file.readlines():
        data.append(line.strip())
    file.close()

    data = [
        ".#....",
        "....#",
        ".....",
        "#....",
        "...#."
    ]
    forestWidth = len(data[0])
    for i in range(len(data)):
        for j in range(len(data[i])):
            if data[i][j] == "#":
                coordinateData.append((i,j))

    return coordinateData, forestWidth


def findNumSquares(forest):
    forestData, forestWidth = readFile(forest)
    squareSet = {}
    print(forestData)

    for squareWidth in range(1, forestWidth-1):
        #print(squareWidth)
        for mainCoordinate in forestData:
            tempSet = {mainCoordinate}
            for secondaryCoordinate in forestData:
                flag = True
                flagFailCounter = 0
                #print("-=-==-=-=-==-=-")
                for comparisonCoordinate in tempSet:
                    #print(secondaryCoordinate, comparisonCoordinate)
                    if not (abs(secondaryCoordinate[0] - comparisonCoordinate[0])+ abs(secondaryCoordinate[1] - comparisonCoordinate[1])) == squareWidth:
                        if flagFailCounter == 0:
                            flagFailCounter += 1
                        else:
                            flag = False
                if flag:
                    tempSet.add(secondaryCoordinate)
                print(tempSet)
            if len(tempSet) == 4:
                squareSet.add(tempSet)

    return len(squareSet)
                


               
print(findNumSquares("3.txt"))