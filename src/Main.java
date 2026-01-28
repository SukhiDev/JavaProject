class car { //blueprint or template
    void drive(int a) {
        System.out.println("Car is driving" +a);
    }

    int sum(int a) {  //formmal parameter
        return a+a;
    }

    //void function() simple function
    // int function() //return type function
    // int function (int a) // return type function with arg
    // void function (int a) //simple function with arg.
}

class Main {
    static void main(String[] args) {
        car c = new car(); // real instance or object of a class
        c.drive(8);
        c.sum(7);
        System.out.println(c.sum(5));  //actual parameter


    }
}