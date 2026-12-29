class Main{
    public static void main(String args[]){
        String str="Hello";
        String rev="";
        for(int i=str.length()-1;i>=0;i--){//43210
            rev=rev+str.charAt(i);//olleH

        }
        System.out.println(rev);
    }
}