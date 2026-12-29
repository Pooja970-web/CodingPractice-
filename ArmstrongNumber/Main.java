class Main{
    //153=1^3+5^3+3^3
    public static void main(String[] args) {
        int n=153;
        int original=n;
        int sum=0;
        int digits=String.valueOf(n).length();
        //String.valueOf(n) --यह integer को String में convert करता है।
        while(n!=0){
            //n=153,15,1
            int digit=n%10;
            sum=sum+(int)Math.pow(digit,digits);//0+3^3=27 ,27+5^3=152,152+1^3=153
            System.out.println(sum);//27,152 , 153
            n=n/10;
        }

        if(sum==original){
            System.out.println("Armstrong number");
        }else{
            System.out.println("Not an Armstrong number");
        }

    }
}