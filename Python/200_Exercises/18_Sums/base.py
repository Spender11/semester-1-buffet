y = int(input("Enter a number that I will count too: "))
Sum = 0

for x in range(0, y):
    print(x+1, end="+")
    Sum = x + Sum
print("")
print(Sum)
print("The sum of values from 1 to " + str(y) + " is " +str(Sum))