package week10;


/**
 * Write a description of class ManagementStudent here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

    class ManagementStudent extends Student {

    public ManagementStudent(int rollNo, String name, int marks) {
        super(rollNo, name, marks);
    }

    @Override
    public String calculateResult() {
        // Using super.calculateResult()
        if (getMarks() >= 45) {
            return "Pass (Management)";
        } else {
            return super.calculateResult();
        }
    }

    public String calculateResult(int graceMarks) {
        int total = getMarks() + graceMarks;
        return (total >= 45) ? "Pass with Grace (Management)" : "Fail";
    }
}