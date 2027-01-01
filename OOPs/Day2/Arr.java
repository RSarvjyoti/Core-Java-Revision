class Arr {
    public static void  main( String arg[]){
       int[] arr = {1,2,3,4};
       for(int i=0; i<arr.length; i++){
        System.out.print(arr[i]+" ");
       }

       System.out.println();

       int arr1[] = new int[4];
       arr1[0] = 20;
       arr1[1] = 30;
       arr1[2] = 40;
       arr1[3] = 50;

       for(int num : arr1){
        System.out.print(num + " ");
       }
    }
}