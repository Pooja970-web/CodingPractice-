class Main{
    public static void main(String[] args) {
     
    int arr[]={56,76,5,6,8,9,0,65};
    int largest=arr[0];
    int secondLargest=arr[0];
    for(int i=0;i<arr.length;i++){
        if(arr[i]>largest){//56>56,76>56,5>76 6>76 8>76 9>76 0>76 65>76
            secondLargest=largest;//0 56 
            largest=arr[i];//56  76
        }          //65>56&&65!=76
        else if(arr[i]>secondLargest && arr[i]!=largest){//
            secondLargest=arr[i];//65
        }
    }
    System.out.println("Second largest element is: "+secondLargest);
    }
}