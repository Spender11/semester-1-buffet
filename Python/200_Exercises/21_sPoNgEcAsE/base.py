str = "chicken"

# A String variable can be made upper or lower case given the following methods
str = str.lower()
str = str.upper()
# These commands turn the entire String to upper or lower case and stores it back in str

# The following loop goes through each letter in str one by one. 
# char becomes each letter for each loop!
Text = input ("Enter in text for me to make it wonky... ")
num = 0
for x in Text:
    if num % 2 == 0:
        x = x.upper()
    else:
        x = x.lower()
    num = num + 1
    print(x, end = "")
  
    