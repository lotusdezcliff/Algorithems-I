/*
1.1.1 Give the value of each of the following expressions:
a. ( 0 + 15 ) / 2
Ans: 7
b. 2.0e-6 * 100000000.1
Ans: 200.0000002
c. true && false || true && true
Ans: true

1.1.2 Give the type and value of each of the following expressions:
a. (1 + 2.236)/2
Ans: 1.618, double
b. 1 + 2 + 3 + 4.0
Ans: 10.0, double
c. 4.1 >= 4
Ans: true, boolean
d. 1 + 2 + "3"
Ans: "33", string
*/


class Exercise1_1 {
/*
1.1.3 Write a program that takes three integer command-line arguments and prints
equal if all three are equal, and not equal otherwise.
*/
    public static void compareThreeInt(String[] args){
        if (args.length != 3) {System.out.println("Please enter three integer"); return;}
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);
        if ((a == b) && (a == c)){
            System.out.println("equal");
        }
        else {System.out.println("not equal");}
    }
/*
1.1.5 Write a code fragment that prints true if the double variables x and y are both
strictly between 0 and 1 and false otherwise.
*/
    public static void bothZerotoOne(double x, double y){
        if (((0 < x) && (x < 1)) && ((0 < y) && (y < 1))){
            System.out.println("true");
        }else
        {System.out.println("false");}
    }
    public static void main(String[] args) {
        double x = 0.5, y = 1.2;
        //compareThreeInt(args);
        bothZerotoOne(x, y);
    }
}

/*
1.1.4 What (if anything) is wrong with each of the following statements?
a. if (a > b) then c = 0;
=> if (a > b) {c = 0;}
b. if a > b { c = 0; }
=> if (a > b) {c = 0;}
c. if (a > b) c = 0;
=> Correct but better use if (a > b) {c = 0;}
d. if (a > b) c = 0 else b = 0;
=> if (a > b) {c = 0;} else {b = 0;}
*/

