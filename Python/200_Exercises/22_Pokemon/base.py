import requests

pokemon = requests.get("https://pokeapi.co/api/v2/pokemon/pikachu").json()

# Use this JSON formatter to better visualize the JSON from the Pokemon website
# https://jsonformatter.org/json-viewer
name = input("What pokemon do you want? ")
pokemon = requests.get("https://pokeapi.co/api/v2/pokemon/" + name).json()
print(pokemon["name"])
print("The weight of this pokemon is... ")
print(pokemon["weight"])
print("The height of this pokemon is... ")
print(pokemon["height"])
print("This pokemon's ability/abilities is/are... ")
print(pokemon["abilities"][0]["ability"]["name"])
print(pokemon["abilities"][1]["ability"]["name"])
Hm = input("Do you like your pokemon? Enter in do or do not: ")
print("You " + Hm + " like you pokemon!")