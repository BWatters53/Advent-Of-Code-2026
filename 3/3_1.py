def readFile(filename):
    data = []
    dataHeight = 0
    dataWidth = 0

    file = open(filename, "r")
    for line in file.readlines():
        data.append(line)
        dataHeight += 1
    file.close()

    dataWidth = len(data[0])

    return data, dataWidth, dataHeight


def findNumSquares(forest):
    forestData, forestWidth, forestHeight = readFile(forest)
    for row in range(forestWidth):
        for column in range(forestHeight):
            if forestData[row][column] == "#":
                
