import java.util.List;
import java.util.Objects;

public interface GradeRule {
    int validate(Integer grade);
}

public class PercentGradeRule implements GradeRule {
    @Override
    public int validate(Integer grade) {
        if (grade == null || grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Оценка должна быть в диапазоне 0..100");
        }
        return grade;
    }
}

public class FivePointGradeRule implements GradeRule {
    @Override
    public int validate(Integer grade) {
        if (grade == null || grade < 2 || grade > 5) {
            throw new IllegalArgumentException("Оценка должна быть в диапазоне 2..5");
        }
        return grade;
    }
}

public final class GradeCalculator {
    private final GradeRule rule;

    public GradeCalculator(GradeRule rule) {
        this.rule = Objects.requireNonNull(rule);
    }

    public double calculateAverage(List<Integer> grades) {
        Objects.requireNonNull(grades, "Список оценок не должен быть null");

        return grades.stream()
                .mapToInt(rule::validate)
                .average()
                .orElseThrow(() -> new IllegalArgumentException("Список оценок не должен быть пустым"));
    }
}

public class Main {
    public static void main(String[] args) {
        GradeCalculator percent = new GradeCalculator(new PercentGradeRule());
        System.out.println(percent.calculateAverage(List.of(70, 80, 90)));

        GradeCalculator fivePoint = new GradeCalculator(new FivePointGradeRule());
        System.out.println(fivePoint.calculateAverage(List.of(4, 5, 3)));
    }
}
