
public class Student{
    public static void main(String[] args) {
        double[] credit = {3, 3, 2, 1.5, 2.5};

        double[][] grade = {
            {4.0, 3.5, 3.75, 4.0, 3.5},
            {3.5, 3.0, 4.0, 3.5, 3.75},
            
        };

        double totalcredit = 0;

        for (int j = 0; j < 5; j++) {
            totalcredit += credit[j];
        }

        
        for (int i = 0; i < 5; i++) {

            double sum = 0;

            for (int j = 0; j < 2; j++) {
                sum += grade[i][j] * credit[j];
            }

            double cgpa = sum / totalcredit;

            System.out.println("Student " + (i + 1) + 
                               " CGPA: " + cgpa);
        }
    }
}
