public class Lab1 {
      public double calculateBMI(double weight, double height) {
            if (Double.isNaN(weight) || weight < 20.0 || weight > 300.0) {
                  throw new IllegalArgumentException("Weight must be between 20.0 and 300.0 kg");
            }
            if (Double.isNaN(height) || height < 100.0 || height > 250.0) {
                  throw new IllegalArgumentException("Height must be between 100.0 and 250.0 cm");
            }
            double heightInMeters = height / 100.0;
            double rawbmi = weight / (heightInMeters * heightInMeters);
            return Math.round(rawbmi * 10.0) / 10.0;
      }
      public String interpretBMI(double bmi) {
            if  (Double.isNaN(bmi) || bmi < 10.0 || bmi > 100.0) {
                  throw new IllegalArgumentException("BMI must be between 10.0 and 100.0");
            }
            double roundedBMI = Math.round(bmi * 10.0) / 10.0;
            if (roundedBMI < 18.5) {
                  return "Underweight";
            } else if (roundedBMI <= 22.9) {
                  return "Normal";
            } else if (roundedBMI <= 24.9) {
                  return "Overweight";
            } else {
                  return "Obese";
            }
      }
}