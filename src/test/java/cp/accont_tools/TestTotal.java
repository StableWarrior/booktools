package cp.accont_tools;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestTotal {
	
    public static void main(String[] args) {
        List<Entity> entities = Arrays.asList(
            new Entity("A", 10, 20),
            new Entity("B", 30, 40),
            new Entity("A", 5, 15),
            new Entity("B", 10, 10)
        );

        Map<String, int[]> result = entities.stream()
            .collect(Collectors.groupingBy(
                Entity::getCategory,
                Collectors.reducing(new int[]{0, 0}, 
                    entity -> new int[]{entity.getValue1(), entity.getValue2()},
                    (a, b) -> new int[]{a[0] + b[0], a[1] + b[1]})
            ));

        // Вывод результата
        result.forEach((category, sums) -> {
            System.out.println("Category: " + category + ", Sum Value1: " + sums[0] + ", Sum Value2: " + sums[1]);
        });
    }
}
