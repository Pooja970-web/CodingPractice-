class Main{
        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 5};
            int sum=0;
            int n=arr.length+1;//5
            int total=n*(n+1)/2;//5*6/2=15
            for (int i=0;i<arr.length;i++){
                sum+=arr[i];//11
            }
           int missingNumber=total-sum;
           System.out.println("The missing number is: " + missingNumber);
    }
}