public class GradeReporter {

    public void executeGradeReport(double score) {
        if (!validateScore(score)) {
            System.out.println("Invalid Score");
        }

        char letterGrade = calculateLetterGrade(score);

        displayPerformanceMessage(letterGrade);
    }

    private boolean validateScore(double score) {
        return score >= 0.0 && score <= 100.0;
    }

    private char calculateLetterGrade(double score) {
        if (score >= 90.0) return 'A';
        if (score >= 80.0) return 'B';
        if (score >= 70.0) return 'C';
        if (score >= 60.0) return 'D';
        return 'F';
    }

    private void displayPerformanceMessage(char grade) {
        switch (grade) {
            case 'A':
                System.out.println("Excellent work! Grade: A");
                break;
            case 'B':
                System.out.println("Good job! Grade: B");
                break;
            case 'C':
                System.out.println("Satisfactory performance. Grade: C");
                break;
            case 'D':
                System.out.println("Needs improvement. Grade: D");
                break;
            case 'F':
                System.out.println("Failing grade. Please seek help. Grade: F");
                break;
            default:
                System.out.println("Unknown grade");
        }
    }

}