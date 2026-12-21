class BubbleSort{
  {
    public static viod main(String []args){
      int arr={4,2,7,1};
      //non incrising Bubblesort
      sorting(arr);
      for(int x : arr){
        System.out.print(x + " " );
        

      }

    }
  }
  public static viod sorting(int arr[]){
    for(int i=0; i<arr.length ;i++){
      for(int j=0 ; j<arr.length -1-i;j++){
        if(arr[j] < arr[j+1]){
          int A=arr[j];
          arr[j]=arr[j+1];
          arr[j+1] =A;

        }

      }

    }

  }

}
