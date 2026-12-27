def returnMenuList():
	christmasMenu=["Fufu with egusi\n","Two gizdodo\n","Three party jollof\n","Four peppered turkey\n","Five meat pies\n","Six plates of fried rice\n","Seven portions of moi moi\n","Eight pieces of suya\n","Nine pieces of akara\n","Ten puff-puffs\n","Eleven portions of Ofada rice\n","Twelve pieces of grilled chicken\n"]
	return christmasMenu


def theDaysSong(christmasMenu,day):
    if(day >=0 and day<=len(christmasMenu)):
        songOfTheDay =""
        for index in range(day-1,-1,-1):
            if(day != 1):
                songOfTheDay+="And "+christmasMenu[index]if index == 0 else christmasMenu[index]
            else:
                songOfTheDay=christmasMenu[index]
        return songOfTheDay
    return "Do you do Christmas for this long"
def giveDayInWord( day, christmasMenu):
    dayInWord= ""
    christmasDay = christmasMenu[day-1]
    for index in range(len(christmasDay)):
        currentWordIndex = christmasDay[index]
        if(currentWordIndex == ' '):
            break
        dayInWord+=currentWordIndex
    if(dayInWord=="Fufu"):return "first"
    elif(dayInWord == "Two"):return "second"
    elif(dayInWord == "Three"):return "third"
    elif(dayInWord == "Four"):return "fourth"
    elif(dayInWord == "Five"):return "fifth"
    elif(dayInWord == "Six"):return "sixth"
    elif(dayInWord == "Seven"):return "seventh"
    elif(dayInWord == "Eight"):return "eigth"
    elif(dayInWord == "Nine"):return "nineth"
    elif(dayInWord == "Ten"):return "tenth"
    elif(dayInWord == "Eleven"):return "eleventh"
    elif(dayInWord == "Twelve"):return "twelveth"
    else: return "Do you do Christmas for this long"

day = int(input("What day of Christmas is it:  "))
christmasMenu = returnMenuList()

while(day != 0):
    dayInWord = giveDayInWord(day,christmasMenu)
    print("On the day "+dayInWord+" of Christmas, my MAGGI gave to me:%n")
    print(theDaysSong(christmasMenu,day))
    day -=1





