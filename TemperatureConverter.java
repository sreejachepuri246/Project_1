// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class TemperatureConverter {
   public TemperatureConverter() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.println("=== Temperature Converter ===");
      System.out.println("1. Celsius to Fahrenheit");
      System.out.println("2. Celsius to Kelvin");
      System.out.println("3. Fahrenheit to Celsius");
      System.out.println("4. Fahrenheit to Kelvin");
      System.out.println("5. Kelvin to Celsius");
      System.out.println("6. Kelvin to Fahrenheit");
      System.out.print("Enter your choice (1-6): ");
      int var2 = var1.nextInt();
      switch (var2) {
         case 1:
            System.out.print("Enter temperature in Celsius: ");
            double var11 = var1.nextDouble();
            double var16 = var11 * (double)9.0F / (double)5.0F + (double)32.0F;
            System.out.println("Fahrenheit = " + var16);
            break;
         case 2:
            System.out.print("Enter temperature in Celsius: ");
            double var10 = var1.nextDouble();
            double var15 = var10 + 273.15;
            System.out.println("Kelvin = " + var15);
            break;
         case 3:
            System.out.print("Enter temperature in Fahrenheit: ");
            double var9 = var1.nextDouble();
            double var14 = (var9 - (double)32.0F) * (double)5.0F / (double)9.0F;
            System.out.println("Celsius = " + var14);
            break;
         case 4:
            System.out.print("Enter temperature in Fahrenheit: ");
            double var8 = var1.nextDouble();
            double var13 = (var8 - (double)32.0F) * (double)5.0F / (double)9.0F + 273.15;
            System.out.println("Kelvin = " + var13);
            break;
         case 5:
            System.out.print("Enter temperature in Kelvin: ");
            double var7 = var1.nextDouble();
            double var12 = var7 - 273.15;
            System.out.println("Celsius = " + var12);
            break;
         case 6:
            System.out.print("Enter temperature in Kelvin: ");
            double var3 = var1.nextDouble();
            double var5 = (var3 - 273.15) * (double)9.0F / (double)5.0F + (double)32.0F;
            System.out.println("Fahrenheit = " + var5);
            break;
         default:
            System.out.println("Invalid choice!");
      }

      var1.close();
   }
}
