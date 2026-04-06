import java.util.*;

public class Qone {

    public static class Triangle{
        private Point A, B, C;
        private double EPSILON = 0.00001;

        public Triangle(int[][] Coordinates){
            if(!sizeCheck(Coordinates)){
                throw new IllegalArgumentException("Coordinates must be 3x2");
            }
            A = new Point(Coordinates[0][0], Coordinates[0][1]);
            B = new Point(Coordinates[1][0], Coordinates[1][1]);
            C = new Point(Coordinates[2][0], Coordinates[2][1]);

        }
        public double area(){
            double area = Math.abs( A.x*(B.y - C.y) + B.x*(C.y - A.y) + C.x*(A.y - B.y) ) / 2.0;
            return area;
        }
        private double sideLength(Point A, Point B){
            double side = Math.sqrt( Math.pow((B.x - A.x),2) + Math.pow((B.y - A.y),2) );
            return side;
        }
        public boolean isTriangle(){
            if(area() > EPSILON){
                return true;
            }
            return false;
        }
        public void type(){
            if(!isTriangle()){
                System.out.print("We ain't even a Triangle");
                return;
            }
            double s1 = sideLength(A, B);
            double s2 = sideLength(B, C);
            double s3 = sideLength(C, A);
            if(Math.abs(s1 - s2) < EPSILON && Math.abs(s2 - s3) < EPSILON){
                System.out.print("Triangle is Equilateral");
            }
            else if(Math.abs(s1 - s2) < EPSILON || Math.abs(s2 - s3) < EPSILON || Math.abs(s3 - s1) < EPSILON){
                System.out.print("Triangle is isoceles ");
            }
            else {
                System.out.print("Triangle is scalene ");
            }

            double[] sideSq = { Math.pow(s1, 2), Math.pow(s2, 2) , Math.pow(s3, 2) };
            Arrays.sort(sideSq);
            if(Math.abs( sideSq[2] - (sideSq[0] + sideSq[1]) ) < EPSILON){
                System.out.println( "& right-angled");

            } else {System.out.println("& not right-angled");}
        }
    
        private static boolean sizeCheck(int[][] Coord){
            return (Coord.length==3) && (Coord[0].length == 2);
        }

        private class Point{
            int x;
            int y;
            private Point(int x, int y){
                this.x = x;
                this.y = y;
            };
        }
    }
public static void main(String[] args) {
    int[][] case1 = {{0, 0}, {0, 3}, {4, 0}};
    Triangle t1 = new Triangle(case1);
    System.out.println("\nCase 1: \nDimensions: "+Arrays.toString(case1[0])+", "+Arrays.toString(case1[1])+", "+Arrays.toString(case1[2]));
    t1.type();
    System.out.println("Area of the triangle is: " + t1.area()) ;


    int[][] case2 = {{1, 1}, {2, 2}, {3, 3}};
    Triangle t2 = new Triangle(case2);
    System.out.println("\nCase 2: \nDimensions: "+Arrays.toString(case2[0])+", "+Arrays.toString(case2[1])+", "+Arrays.toString(case2[2]));
    t2.type();
    
}
}