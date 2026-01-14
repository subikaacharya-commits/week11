package week10;


class ScienceStudent extends Student {

    public ScienceStudent(int rollNo, String name, int marks) {
        super(rollNo, name, marks);
    }

    @Override
    public String calculateResult() {
        if (getMarks() >= 50) {
            return "Pass (Science)";
        } else {
            return super.calculateResult();
        }
    }

    public String calculateResult(int graceMarks) {
        int total = getMarks() + graceMarks;
        return (total >= 50) ? "Pass with Grace (Science)" : "Fail";
    }
}
