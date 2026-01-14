#Run "pip install yfinance" in a terminal
thislist = ["NVDA", "NKE", "AMZN", "NFLX", "CAKE", "APPL", "A", "AA", "AAL", "AAM"]
import yfinance as yf


for i in range(10):
    print(thislist[i])
    stock = yf.Ticker(thislist[i])
    current_price = stock.history(period="1d")["Close"][0]
    info = stock.info
    
    print(info["longName"])
    print(info["website"])
    print(" Current Price:", current_price)
    
ticker = input("What company do you want? Enter in as a ticker:")
stock = yf.Ticker(ticker)
current_price = stock.history(period="1d")["Close"][0]
info = stock.info
print(info["longName"])
print(info["website"])
print(" Current Price:", current_price)
current_price = stock.history(period="1d")["Close"][0]