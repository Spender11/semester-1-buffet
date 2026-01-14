import random
thislist = [
    "Whats the difference between a poorly dressed man on a unicycle and a well dressed man on a bicycle? Attire.", 
    "Why do cows wear bells? Because their horns dont work!",  
    "What is the least spoken language in the world? Sign language.", 
    "How do you generate a random string? Put a Windows user in front of Vim and tell them to exit.", 
    "Why did the JavaScript heap close shop? It ran out of memory."
]
rand_num = int(random.random() * 5)
print(rand_num)
print(thislist[rand_num])

