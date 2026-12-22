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
    '''data = [".##..",
            ".##.#",
            ".....",
            "#.##.",
            "..##."]
    dataWidth = 5
    dataHeight = 5'''

    return data, dataWidth, dataHeight


def findNumSquares(forest):
    forestData, forestWidth, forestHeight = readFile(forest)
    total = 0

    #print(forestData)
    for i in range(1,forestWidth):
        for j in range(forestWidth-i):
            for k in range(forestHeight-i):
                #print(i, j, k)
                #print(forestData[j][k] == "#", forestData[j+i][k] == "#", forestData[j+i][k+i] == "#", forestData[j][k+i] == "#")
                if forestData[j][k] == "#" and forestData[j+i][k] == "#" and forestData[j+i][k+i] == "#" and forestData[j][k+i] == "#":
                    total += 1

    return "Total Number Of Squares: " + str(total)


               
print(findNumSquares("3.txt"))