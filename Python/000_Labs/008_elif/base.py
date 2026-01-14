num1 = int(input("Please enter a number: "))
OPERATION_of_MATHIMICATION = input("Please enter an operation: ")
num2 = int(input("Please enter another number: "))
Result = 0
if OPERATION_of_MATHIMICATION == "-":
    Result = num1 - num2
elif OPERATION_of_MATHIMICATION == "+":
    Result = num1 + num2
elif OPERATION_of_MATHIMICATION == "/":
    Result = num1 / num2
elif OPERATION_of_MATHIMICATION == "*":
    Result = num1 * num2
else:
    print("Try again...")
    
print(f"{num1} {OPERATION_of_MATHIMICATION} {num2} = {Result}")
    