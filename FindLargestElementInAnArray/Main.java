class Main{
    public static void main(String[] args) {
        int [] arr={10,20,35,4,5,6,7,8,9};
        int largest=arr[0];
        for(int i=0;i<arr.length;i++){//0,9
           if(arr[i]>largest){//10>10  20>10, 35>20,4>35,5>35,6>35,7>35,8>35,9>35
            largest=arr[i];//0, 20,35,
           }
        }
        System.out.println("Largest element is: "+largest);
    }
}