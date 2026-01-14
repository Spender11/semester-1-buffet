import random
How_many_nums = int(input("How many random numbers would like monseiur?... "))
rands = []

for x in range(0, How_many_nums):
    rand_num = int(random.random() * 10 + 1 ) 
    rands.append(str(rand_num))

print(", ".join(rands))
    
