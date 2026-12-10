public class Duck {
    int size;
    public Duck(int duckSize) {
        System.out.println("Quack");
        size = duckSize;
        System.out.println("size is " + size);
    }

    public Duck(){
        size = 27;
        System.out.println("size is "+size);
    }
}
// terrible way to provide a default value:
//public Duck(int newSize) {
//  if (newSize == 0) {
//    size = 27;
//  } else {
//    size = newSize;
//  }
//}
