package model.Rules;

import java.util.List;

public record Fine(

        String plateNumber,
        List<Violation> violations) {

    public int AllFinesAmount() {
        int total = 0;
        for (Violation v : violations) {
            total += v.fineAmount();
        }
        return total;
    }
}
