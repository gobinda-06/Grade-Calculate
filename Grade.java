class Grade
{
    public static void main (String[] args) 
    {

    char grade = 'B';
    System.out.println("Your grade is " + grade);

    char grade1 = (char)(grade + 8);
    System.out.println("Your new grade is " + grade1);

    char grade2 = (char)(grade1 - 8);
    System.out.println("Your old grade is " + grade2);

    }
}