class Main{
    public static void main(String[] args) {
        int arr[]={5,4,3,2,1};
        System.out.println("Original array is: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();   
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){//5>4,5>3,5>2,5>1,4>3,4>2,4>1,3>2,3>1,2>1
                    int temp=arr[i];//temp=5,4,3,2
                    arr[i]=arr[j];//arr[i]=4,3,2,1
                    arr[j]=temp;//arr[j]=5,4,3,2
                }
            }
        }
        System.out.println("Sorted array is: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}