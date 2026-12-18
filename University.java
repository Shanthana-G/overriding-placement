
class Examination {

    void calculateResult() {
        System.out.println("General Examination Result");
    }
}

class TheoryExamination extends Examination {

    double written = 80;
    double internal = 90;

    @Override
    void calculateResult() {
        double result = (written * 0.80) + (internal * 0.20);
        System.out.println("Theory Result: " + result);
    }
}

class PracticalExamination extends Examination {

    double practical = 85;
    double viva = 90;

    @Override
    void calculateResult() {
        double result = (practical * 0.60) + (viva * 0.40);
        System.out.println("Practical Result: " + result);
    }
}

class ProjectExamination extends Examination {

    double project = 90;
    double presentation = 80;

    @Override
    void calculateResult() {
        double result = (project * 0.70) + (presentation * 0.30);
        System.out.println("Project Result: " + result);
    }
}

public class University {

    public static void main(String[] args) {

        Examination e[] = new Examination[3];

        e[0] = new TheoryExamination();
        e[1] = new PracticalExamination();
        e[2] = new ProjectExamination();

        for(int i = 0; i < e.length; i++) {
            e[i].calculateResult();
        }
    }
}
