package org.example.filters;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import org.example.filters.wrapperClasses.TrimRequestWrapper;

import java.io.IOException;

@WebFilter("/register")
public class TrimFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain
    ) throws IOException, ServletException {

        HttpServletRequest httpRequest =
                (HttpServletRequest) request;

        TrimRequestWrapper wrappedRequest =
                new TrimRequestWrapper(httpRequest);

        chain.doFilter(wrappedRequest, response);
    }
}