import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.stream.*;

public class lab13 {

    private ArrayList<Integer> values = new ArrayList<>();

    public void readData(String filename) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;
            while ((line = br.readLine()) != null) {
                values.add(Integer.parseInt(line.trim()));
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public long getTotalCount() {
        return values.stream().count();
    }

    public long getOddCount() {
        return values.stream().filter(n -> n % 2 != 0).count();
    }

    public long getEvenCount() {
        return values.stream().filter(n -> n % 2 == 0).count();
    }

    public long getDistinctGreaterThanFiveCount() {
        return values.stream().filter(n -> n > 5).distinct().count();
    }

    public Integer[] getResult1() {
        return values.stream()
            .filter(n -> n % 2 == 0 && n > 5 && n < 50)
            .sorted()
            .toArray(Integer[]::new);
    }

    public Integer[] getResult2() {
        return values.stream()
            .map(n -> n * n * 3)
            .limit(50)
            .toArray(Integer[]::new);
    }

    public Integer[] getResult3() {
        return values.stream()
            .filter(n -> n % 2 != 0)
            .map(n -> n * 2)
            .sorted()
            .skip(20)
            .distinct()
            .toArray(Integer[]::new);
    }
}
