//1.) Is even
public class IsEven {

    public static int isEven(int num) {
        if (num % 2 == 0)
            return 2;  
        else
            return 1;  
    }

    public static void main(String[] args) {
        System.out.println(isEven(4));   
        System.out.println(isEven(5));   
        System.out.println(isEven(0));   
        System.out.println(isEven(-8));  
    }
}


//2.) Is odd
public class IsOdd {

    // Function to check if a number is odd
    public static int isOdd(int num) {
        if (num % 2 != 0)
            return 2;  
        else
            return 1;  
    }

    public static void main(String[] args) {
        System.out.println(isOdd(5));   
        System.out.println(isOdd(4));   
        System.out.println(isOdd(0));   
        System.out.println(isOdd(-3));  
    }
}

//3.)
public class LastDigit {
    public static int lastDigit(int num) {
        return Math.abs(num % 10);
    }

    public static void main(String[] args) {
        System.out.println(lastDigit(197));    
        System.out.println(lastDigit(-197));   
        System.out.println(lastDigit(0));      
        System.out.println(lastDigit(-5));     
    }
}

//4.)
public class SecondLastDigit {
    public static int secondLastDigit(int num) {
        num = Math.abs(num);
        if (num < 10) {
            return -1;  
        } else {
            return (num / 10) % 10;
        }
    }

    public static void main(String[] args) {
        System.out.println(secondLastDigit(197));    
        System.out.println(secondLastDigit(-197));   
        System.out.println(secondLastDigit(5));      
        System.out.println(secondLastDigit(84));     
}

//5.)
public class AddLastDigits {
    public static int addLastDigits(int input1, int input2) {
        int last1 = Math.abs(input1 % 10);
        int last2 = Math.abs(input2 % 10);
        return last1 + last2;
    }

    public static void main(String[] args) {
        System.out.println(addLastDigits(267, 154));      
        System.out.println(addLastDigits(267, -154));   
        System.out.println(addLastDigits(-267, 154));    
        System.out.println(addLastDigits(-267, -154));   
    }
}

//6.)


