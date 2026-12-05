package org.example.filter;

public class BeginStringFilter implements Filter {
    private final String pattern;
    public BeginStringFilter(String pattern) {
        if (pattern == null) {
            throw new IllegalArgumentException("Образец не может быть null");
        }
        this.pattern = pattern;
    }

    public String getPattern() {
        return pattern;
    }

    @Override
    public boolean apply(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith(pattern);
    }
}
