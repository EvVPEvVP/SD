//Functional style
import java.util.List;
import java.util.Objects;

public final class GradeCalculator {

    public double calculateAverage(List<Integer> grades) {
        Objects.requireNonNull(grades, "Список оценок не должен быть null");

        return grades.stream()
                .mapToInt(this::requireValidGrade)
                .average()
                .orElseThrow(() -> new IllegalArgumentException("Список оценок не должен быть пустым"));
    }

    private int requireValidGrade(Integer grade) {
        if (grade == null || grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Оценка должна быть в диапазоне 0..100");
        }
        return grade;
    }
}
