def readFile(filename):
    data = []
    dataHeight = 0
    dataWidth = 0

    file = open(filename, "r")
    for line in file.readlines():
        data.append(line.strip())
        dataHeight += 1
    file.close()

    dataWidth = len(data[0])
    '''data = ["#..#..#",
            ".......",
            ".......",
            "#..#..#",
            ".......",
            ".......",
            "#..#..#"
            ]
    dataWidth = 7
    dataHeight = 7'''

    return data, dataWidth, dataHeight


def findNumSquares(forest):
    forestData, forestWidth, forestHeight = readFile(forest)
    total = 0

    #print(forestData)
    for squareWidth in range(1,forestWidth):
        for turnFactor in range(0,squareWidth):
            for x in range(forestWidth-squareWidth):
                for y in range(forestHeight-squareWidth):
                    if forestData[x+turnFactor][y] == "#" and forestData[x+squareWidth][y+turnFactor] == "#" and forestData[x+squareWidth-turnFactor][y+squareWidth] == "#" and forestData[x][y+squareWidth-turnFactor] == "#":
                        total += 1
                        #print("("+str(x)+","+str(y)+"): "+str(turnFactor)+", "+str(squareWidth))

    return "Total Number Of Squares: " + str(total)


               
print(findNumSquares("3.txt"))