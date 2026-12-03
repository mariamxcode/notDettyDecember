number = 0
balance = 1000
atm_menu="Welcome to OUR Bank\n1.Deposit\n2.Withdraw\n3.Check Balance\n-1. Exit"
while(number != -1):
    print(atm_menu)
    number = int(input("Choose an Option:"))
    match(number):
        case 1:
            deposit_amount = int(input("Enter Amount: "))
            if deposit_amount  <= 99:
                print("This Amount is too small to be Deposited")
            else:
                balance +=deposit_amount;
                print(deposit_amount," Successfully added")
                print("Total Balance: ",balance);
        case 2:
            withdraw_amount = int(input("Enter Amount: "))
            if withdrw_amount  > balance:
                print("Insufficient Fund")
            else:
                balance -=withdraw_amount;
                print(withdraw_amount," Successfully withdrawed")
                print("Total Balance: ",balance)
        case 3:
            print("Total Balance: ", balance)
        case -1:
            break
