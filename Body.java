public class Body {
    public static void MassIndex(double weight, double height) {
        double bmi = weight / (height * height);
        
        if (bmi < 18.5) {
            System.out.println("Underweight: less than 18.5");
        } else if (bmi <= 24.9) {
            System.out.println("Normal: between 18.5 and 24.9");
        } else if (bmi <= 29.9) {
            System.out.println("Overweight: between 25 and 29.9");
        } else {
            System.out.println("Obesity: 30 or greater");
        }
    }
    public static void main(String[] args) {
        MassIndex(68.4, 1.77);
    }
}