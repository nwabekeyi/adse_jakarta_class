package org.example.filters.wrapperClasses;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;

public class TrimRequestWrapper
        extends HttpServletRequestWrapper {

    public TrimRequestWrapper(
            HttpServletRequest request) {

        super(request);
    }

    @Override
    public String getParameter(String name) {

        String value = super.getParameter(name);

        if (value == null) {
            return null;
        }

        return value.trim();
    }
}
