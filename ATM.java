class ATMDetails
{
        String card_type="debit";
        private static int pin=2004;
        int card_no=12345;
        int amount=6000;
        public void setPin(int newpin)
        {
            this.pin=newpin;
            System.out.println("pin changed successfully");
        }
        public int getpin()
        {
            return this.pin;
        }
    }

class ATM
{
    public static void main(String args[])
    {
    ATMDetails sbi = new ATMDetails();
    System.out.println(sbi.getpin());
    sbi.setPin(1212);
    System.out.println(sbi.getpin());
    }

}
