import java.util.Scanner;

/*Initial code:
Scanner sc = new Scanner(System.in);
System.out.println("Enter the length of the rectangle: ");
int length = sc.nextInt();
System.out.println("Enter the width of the rectangle: ");
int width = sc.nextInt();
System.out.println("Enter the character to print: ");
char printChar = sc.next().charAt(0);
sc.close();
System.out.println("The area of the rectangle is: " + length * width);
System.out.println("The perimeter of the rectangle is: " + 2 * (length + width));

for (int i = 0; i < length; i++) {
  for (int j = 0; j < width; j++) {
    System.out.print(printChar);
  }
  System.out.println();

  */


public class PrintRectDriver {
  public static void main(String[] args) {
    PrintRectangle rect = new PrintRectangle();
    rect.draw();

  }
  
  public static class PrintRectangle {
    public void draw(){
      System.out.println("Stub: draw() method was called.");
    }
  }
  
}