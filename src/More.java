public class More {

//    public static void printArray(int arr[]){
//        for (int i = 0; i < arr.length; i++) {
//        System.out.print(arr[i]+" ");
//        }
//    }

    // Todo Quick Sort



    // Todo Recursion

    // Q Print numbers
//    public static void recursion(int n){
//        if (n==6) return; // BASE CASE from were we start returning to the main function
//        System.out.println(n);
//        recursion(n+1); // This function will call itself again and again until it reaches to the Base Case
//    }

    // Q Sum of n natural numbers
//    public static void sum(int i, int n, int sum){
//        if (i == n+1){
//            System.out.println(sum);
//            return;
//        }
//        sum += i;
//        sum(i+1, n, sum);
//    }

    // Q Factorial
//    public static int factorial(int n) {
//        if (n == 1 || n== 0){
//            return 1;
//        }
//        int fact_nm1 = factorial(n-1);
//        int fact_n = n * fact_nm1;
//        return fact_n;
//    }

    //Fibonacci Sequence
//    public static void fibo(int a, int b, int n) {
//        if (n== 0){
//            return;
//        }
//        int c = a+b;
//        System.out.print(c+", ");
//        fibo(b ,c , n-1);
//    }

    // X^n calculate
    public static  int power(int x, int n){
        if( n==1) return 1;
        if(x == 0) return 0;
        int pow_nm1 = power(x , n-1);
        int pow_n= x * pow_nm1;
        return pow_n;
    }

    public static void main(String[] args) {
//       StringBuilder s = new StringBuilder("Govind");
//       s.setCharAt(4, 'm');
//
//        s.insert(2, 'g');
//        System.out.println(s);
//
//        s.delete(1 , 3);
//        System.out.println(s);
//
//        s.append('g');
//        s.append('f');
//        System.out.println(s);

        // TODO BIT MANIPULATION

        // Get Bit
//        System.out.println("Enter a operation number ( 0 or 1): \n" +
//                "Enter position of update: ");
//        Scanner sc = new Scanner(System.in);
//        int oper = sc.nextInt();
//        Scanner s = new Scanner(System.in);
//        int pos = sc.nextInt();
//        int n = 5;
//        int bitMask = 1<<pos;


//        if ((bitMask & n) == 0){
//            System.out.println("0");
//        }else System.out.println("1");

        // Set Bit
//        int result = bitMask | n;
//        System.out.println(result);

        // CLear bit
//       int NBitmask = ~bitMask;
//       int res = NBitmask & n;
//        System.out.println(res);

        // Update bit

//        if (oper == 1){
//            //Set
//            int newBitmask = bitMask | n;
//            System.out.println(newBitmask);
//        }else {
//            // Clear
//            int NotBitmask = ~(bitMask);
//            int newBitMask = NotBitmask & n;
//            System.out.println(newBitMask);
//        }


        // Todo Sorting Algorithms

//        int arr[] = {8 , 7 , 2, 1, 3};

        // Bubble sort
        // Time complexity = O(n^2)

//        for (int i = 0; i <arr.length - 1 ; i++) {
//            for (int j = 0; j < arr.length -i -1 ; j++) {
//                if (arr[j] > arr[j +1]){
//                    //swap
//                    int temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                }
//            }
//        }

        // Selection Sort
        // TIme complexity = O(n^2)

//        for (int i = 0; i < arr.length -1 ; i++) {
//            int smallest = i;
//            for (int j = i +1; j < arr.length ; j++) {
//                    if (arr[smallest] > arr[j]){
//                        smallest = j;
//                    }
//            }
//            int temp = arr[i];
//            arr[i] = arr[smallest];
//            arr[smallest] = temp;
//        }

        // Insertion sort
        // TIme complexity = O(n^2)

        // TIme complexity = O(n ^ 2 )
//        for (int i = 1; i < arr.length ; i++) {
//            int current = arr[i];
//            int j = i-1;
//            while(j >= 0 && current < arr[j]){
//                arr[j+1] = arr[j];
//                j--;
//            }
//            //placement
//            arr[j+1] = current;
//        }
//            printArray(arr);

//        System.out.println(factorial(5));
//        int a = 0 , b = 1;
//        System.out.print(a+", ");
//        System.out.print(b+", ");
//        int n = 7;
//        fibo(a, b ,n-2);

//        System.out.println(power(5, 7));

        // Todo Quick Sort

        

    }
}
