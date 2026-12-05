package org.example.filter;

public class EndStringFilter implements Filter {
    private final String pattern;

    public EndStringFilter(String pattern) {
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
        return str.endsWith(pattern);
    }
}
