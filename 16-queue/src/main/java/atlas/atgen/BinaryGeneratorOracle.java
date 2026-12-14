package atlas.atgen;

import java.util.ArrayList;
import java.util.List;

/** The same numbers written straight from the integers, used only to check the generator. */
public final class BinaryGeneratorOracle {
    public List<String> generate(int count) {
        List<String> values = new ArrayList<>();
        for (int value = 1; value <= count; value++) {
            values.add(Integer.toBinaryString(value));
        }
        return values;
    }
}
