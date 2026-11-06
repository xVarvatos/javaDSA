class array1 {
  public static  int sum(int arr[], int n) {
      int Sum=0;
      for(int i =0; i<n; i++){
        Sum += arr[i];
      }
      return Sum;
    }
  public static void main(String[] args){
    int n =5;
    int arr[]={1,2,3,4,5};
    int result = sum(arr,n);
    System.out.print(result);
  }
}