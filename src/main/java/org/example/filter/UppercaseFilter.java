package org.example.filter;

public class UppercaseFilter implements Filter {
    @Override
    public boolean apply(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return Character.isUpperCase(str.charAt(0));
    }
}
