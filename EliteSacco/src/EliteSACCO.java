import java.util.Scanner;

public class EliteSACCO {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // (i) Using For Loop
        System.out.println("=== ELITE SACCO INVESTMENT CALCULATOR (FOR LOOP) ===");
        System.out.print("Enter number of teachers: ");
        int numTeachers = scanner.nextInt();
        
        double totalInvestmentFor = 0;
        for (int i = 1; i <= numTeachers; i++) {
            System.out.print("Enter principal amount for teacher " + i + ": UGX ");
            double principal = scanner.nextDouble();
            System.out.print("Enter time period (years) for teacher " + i + ": ");
            int time = scanner.nextInt();
            
            double interestRate = 0.05; // 5%
            double amount = principal * Math.pow(1 + interestRate, time);
            totalInvestmentFor += amount;
            
            System.out.printf("Teacher %d investment value after %d years: UGX %.2f%n", 
                            i, time, amount);
        }
        System.out.printf("Total investment value (For Loop): UGX %.2f%n%n", totalInvestmentFor);
        
        // (ii) Using While Loop
        System.out.println("=== ELITE SACCO INVESTMENT CALCULATOR (WHILE LOOP) ===");
        System.out.print("Enter number of teachers: ");
        int count = scanner.nextInt();
        
        double totalInvestmentWhile = 0;
        int teacherCount = 1;
        
        while (teacherCount <= count) {
            System.out.print("Enter principal amount for teacher " + teacherCount + ": UGX ");
            double principal = scanner.nextDouble();
            System.out.print("Enter time period (years) for teacher " + teacherCount + ": ");
            int time = scanner.nextInt();
            
            double interestRate = 0.05; // 5%
            double amount = principal * Math.pow(1 + interestRate, time);
            totalInvestmentWhile += amount;
            
            System.out.printf("Teacher %d investment value after %d years: UGX %.2f%n", 
                            teacherCount, time, amount);
            teacherCount++;
        }
        System.out.printf("Total investment value (While Loop): UGX %.2f%n", totalInvestmentWhile);
        
        scanner.close();
    }
}