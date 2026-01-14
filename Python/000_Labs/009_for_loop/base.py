length = int(input("Please enter a line length: "))
direction = input("Do you want a horizantal (h) or vertical (v) line? ")
for x in range(0, length):
    if direction == "h":
        print("*", end="")
    elif direction == "v":
        print("*")
    