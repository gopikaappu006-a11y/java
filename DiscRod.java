class DiscRod
{
    public static void move(int n ,char source,char aux,char destination)
    {
        if(n==1)
        {
            System.out.println("move disk 1 from "+source+" to "+destination);
            return;
        }
        move(n-1,source,destination,aux);
        System.out.println("move disk "+n+ " from "+source+" to "+destination);
        move(n-1,aux,source,destination);
    }
        public static void main(String args[]){
        int n=4;
        move(n,'A','B','C');
        }
}
