package atlas.printing;

/** Standalone solution: the title of column n is the title of column (n - 1) / 26 followed by the letter for (n - 1) % 26, so the call on the leading part runs first and the letter is written after it returns. */
public final class ExcelTitle {
    public String convertToTitle(int columnNumber) {
        if (columnNumber == 0) return "";
        int index = columnNumber - 1;
        return convertToTitle(index / 26) + (char) ('A' + index % 26);
    }
}
