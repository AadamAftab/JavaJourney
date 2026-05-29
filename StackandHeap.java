class Calculator{
    int num;//instance variable
    public int add(int n1, int n2){//n1 and n2 are local variables
        return n1+n2;
    }
}

public class StackandHeap{
    public static void main(String args[]){
        Calculator obj = new Calculator();
        int r1= obj.add(3, 4);
        System.out.println(r1);
    }
}

//variables are in stack, objects created in heap
//in java array is an object created in heap
//strings are by default immutable. but mutable strings can be made using string buffer