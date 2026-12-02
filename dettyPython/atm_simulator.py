number = 0
balance = 1000
atmMenu="Welcome to OUR Bank\n1.Deposit\n2.Withdraw\n3.Check Balance\n-1. Exit"
while(number != -1):
    print(atmMenu)
    number = int(input("Choose an Option:"))
    match(number):
        case 1:
            depositAmount = int(input("Enter Amount: "))
            if depositAmount  <= 99:
                print("This Amount is too small to be Deposited")
            else:
                balance +=depositAmount;
                print(depositAmount," Successfully added")
                print("Total Balance: ",balance);
        case 2:
            withdrawAmount = int(input("Enter Amount: "))
            if withdrawAmount  > balance:
                print("Insufficient Fund")
            else:
                balance -=withdrawAmount;
                print(withdrawAmount," Successfully withdrawed")
                print("Total Balance: ",balance)
        case 3:
            print("Total Balance: ", balance)
        case -1:
            break
