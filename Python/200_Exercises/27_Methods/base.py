def add(x, y):
    sum = x + y
    return sum
    
def mult(z, b):
    sum = z * b
    return sum
    
def printList(lst):    
    i = 1
    for item in lst:
        print(str(i) + ". " + item)
        i = i + 1
        
def addList(lst):
    sum = 0
    for num in lst:
        sum = sum + num
    return sum
    
    
#---------------------------------
ans = add(5, 7)
print(ans)

answer = mult(95, 58)
print(answer)


christmasList = ["Lego race cars", "Airpods", "Roblox Gift Card", "RC Car", "Another lego set"]
printList(christmasList)

favoriteNumbers = [41, 20, 777, 7, 10, 23, 13, 76]
print(addList(favoriteNumbers))