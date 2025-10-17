public class SecondLargest {

  public static void main(String[] args) {

    int arr[] = {  7 ,1, 2, 4, 3, 4 , 8,9,9 ,10 };

    int sec = 0;
    int lar = arr[0];

    for (int i = 1; i < arr.length; i++) {
      if (arr[i] > lar) {
        sec = lar;
        lar = arr[i];
      }
      else if(arr[i] > sec && arr[i] < lar){
            sec = arr[i];
      }
    }
    System.out.println(sec + " " + lar);
  }

}
