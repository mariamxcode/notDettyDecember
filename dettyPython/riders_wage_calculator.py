
def wage_calculator(successful_delivery):
    wage = 0
    BASEPAY = 5000
    if successful_delivery < 50:
        wage = (successful_delivery*160)+BASEPAY
    elif successful_delivery < 59:
        wage =  (successful_delivery*200)+BASEPAY
    elif successful_delivery < 69:
        wage =  (successful_delivery*250)+BASEPAY
    else :
        wage = (successful_delivery*500)+BASEPAY
	
    return wage;





print( wage_calculator(80))
print( wage_calculator(25))
