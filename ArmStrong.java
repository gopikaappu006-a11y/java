
class ArmStrong
{
    public static void main(String arg[])
    {
        int n=153;
        int temp=n;
        int temp1=n;
        int count=0,rem;
        while(n>0)
        {
            rem=n%10;
            count++;
            n=n/10;
        }
        int sum=0,base;
        while(temp>0){
            base=temp%10;
            sum+=Math.pow(base,count);
            temp=temp/10;
        }
        if(sum==temp1){
            System.out.println("ArmStrong");
        }
        else{
            System.out.println("Not ARmStrong");
        }
    }
}