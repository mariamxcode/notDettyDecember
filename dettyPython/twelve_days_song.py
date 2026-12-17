def the_days_song(day):
    thing_sent = ["A partridge in a pear tree ","Two turtle doves ","Three French hens ","Four calling birds ","Five golden rings ","Six geese a-laying ","Seven swans a-swimming ","Eight maids a-milking ","Nine ladies dancing ","Ten lords a-leaping ","Eleven pipers piping ","Twelve drummers drumming "];

    if(day >=0 and day<=len(thing_sent)):
        song_of_the_day ="";
        for index in range(day):
            song_of_the_day+=thing_sent[index];
        return song_of_the_day;
    return "Do you have Christmas for the long";
song_of_the_day="";
day = int(input("What day of Christmas is it:  "));
if(day >=0  and day<=12):
    match(day):
        case 1:
            theDay = "first";
            song_of_the_day = the_days_song(day);
            print("On the "+theDay+" my true love sent to me: \n"+song_of_the_day);
        
        case 2:
            theDay = "second";
            song_of_the_day = the_days_song(day);
            print("On the "+theDay+" my true love sent to me: \n"+song_of_the_day);
        
        case 3:
            theDay = "third";
            song_of_the_day = the_days_song(day);
            print("On the "+theDay+" day my true love sent to me: \n"+song_of_the_day);
            
        case 4:
            theDay = "fourth";
            song_of_the_day = the_days_song(day);
            print("On the "+theDay+" day my true love sent to me: \n"+song_of_the_day);
            
        case 5:
            theDay = "fifth";
            song_of_the_day = the_days_song(day);
            print("On the "+theDay+" day my true love sent to me: \n"+song_of_the_day);
        
        case 6:
            theDay = "sixth";
            song_of_the_day = the_days_song(day);
            print("On the "+theDay+" day my true love sent to me: \n"+song_of_the_day);
            
        case 7:
            theDay = "seventh";
            song_of_the_day = the_days_song(day);
            print("On the "+theDay+" day my true love sent to me: \n"+song_of_the_day);
        
        case 8:
            theDay = "eighth";
            song_of_the_day = the_days_song(day);
            print("On the "+theDay+" day my true love sent to me: \n"+song_of_the_day);
        
        case 9:
            theDay = "ninth";
            song_of_the_day = the_days_song(day);
            print("On the "+theDay+" day my true love sent to me: \n"+song_of_the_day);
            
        case 10:
            theDay = "tenth";
            song_of_the_day = the_days_song(day);
            print("On the "+theDay+" day my true love sent to me: \n"+song_of_the_day);
            
        case 11:
            theDay = "eleventh";
            song_of_the_day = the_days_song(day);
            print("On the "+theDay+" day my true love sent to me: \n"+song_of_the_day);

        case 12:
            theDay = "twelfth";
            song_of_the_day = the_days_song(day);
            print("On the "+theDay+" day my true love sent to me: \n"+song_of_the_day);
            
else:
    print(the_days_song(day));






