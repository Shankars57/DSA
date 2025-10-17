import java.util.Arrays;

public class AllocateBooks {
  static int helperFunction(int arr[] , int pages ){

        int students = 1;
        int pagesCount = 0;
        for(int i = 0 ; i<arr.length ; i++){
           if(pagesCount + arr[i] <= pages){
            pagesCount += arr[i];
           }
           else{
            students++;
             pagesCount = arr[i]; 
           
           }
        }

    return students;
  }
   static int  brute(int arr[] , int allocate){
    if( arr.length < allocate ) return -1;
    if (allocate == 1 || arr.length==1 ) return Arrays.stream(arr).sum();

    int low = Arrays.stream(arr).max().getAsInt();
    int high =  Arrays.stream(arr).sum();

    for(int pages = low; pages < high ; pages++ ){
        int cr= helperFunction(arr,pages);
        if(cr == allocate ){
          return pages;
        }
    }


       

    return -1;
   }
   static int allocateBooks(int arr[], int allocate) {
    if (arr.length < allocate) return -1;

    int low = Arrays.stream(arr).max().getAsInt();
    int high = Arrays.stream(arr).sum();
    int result = -1;

    while (low <= high) {
        int mid = (low + high) / 2;
        int students = helperFunction(arr, mid);

        if (students <= allocate) {
            result = mid;
            high = mid - 1; 
        } else {
            low = mid + 1;  
        }
    }
    return result;
}



  public static void main(String[] args) {
    int arr[] = {25,46,28,49,24};
    int allocate = 4;
    System.out.println(brute(arr,allocate));
    System.out.println(allocateBooks(arr,allocate));
    
  }
  
}
