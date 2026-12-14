package atlas.atprefix;

import java.util.ArrayList;
import java.util.List;

/** The NestedInteger interface the platform provides for 385, mirrored so the parser can be checked here. */
public final class NestedInt {
    private Integer value;
    private List<NestedInt> list;

    public NestedInt() {
        list = new ArrayList<>();
    }

    public NestedInt(int v) {
        value = v;
    }

    public boolean isInteger() {
        return value != null;
    }

    public Integer getInteger() {
        return value;
    }

    public void setInteger(int v) {
        value = v;
    }

    public void add(NestedInt ni) {
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(ni);
    }

    public List<NestedInt> getList() {
        return list;
    }

    @Override
    public String toString() {
        if (isInteger()) {
            return String.valueOf(value);
        }
        StringBuilder out = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                out.append(',');
            }
            out.append(list.get(i));
        }
        return out.append(']').toString();
    }
}
