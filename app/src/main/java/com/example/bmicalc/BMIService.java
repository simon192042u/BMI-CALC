package com.example.bmicalc;

public class BMIService {
    // Punkt 5: BMI berechnen
    public double calculateBMI(double weight, double height) {
        if (height <= 0) return 0;

        // Automatisches Umrechnen: Wenn über 3 eingegeben wurde (z.B. 170),
        // wird es als Zentimeter interpretiert und in Meter umgewandelt.
        if (height > 3) {
            height = height / 100;
        }
        return weight / (height * height);
    }

    // Klassifizierung nach WHO
    public String getClassification(double bmi) {
        if (bmi <= 0) return "Ungültig";
        if (bmi < 18.5) return "Untergewicht";
        if (bmi < 25.0) return "Normalgewicht";
        if (bmi < 30.0) return "Übergewicht";
        return "Adipositas (Fettleibigkeit)";
    }
}