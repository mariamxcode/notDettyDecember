
def wageCalculator(successfulDelivery):
    wage = 0
    BASEPAY = 5000
    if successfulDelivery < 50:
        wage = (successfulDelivery*160)+BASEPAY
    elif successfulDelivery < 59:
        wage =  (successfulDelivery*200)+BASEPAY
    elif successfulDelivery < 69:
        wage =  (successfulDelivery*250)+BASEPAY
    else :
        wage = (successfulDelivery*500)+BASEPAY
	
    return wage;





print( wageCalculator(80))
print( wageCalculator(25))
