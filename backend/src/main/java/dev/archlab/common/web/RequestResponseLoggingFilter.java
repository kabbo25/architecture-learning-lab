package dev.archlab.common.web;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Local-development helper: logs every /api request and response body at DEBUG level.
 * Turn it off with logging.level.dev.archlab.common.web=INFO.
 */
@Component
public class RequestResponseLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(RequestResponseLoggingFilter.class);
    private static final int MAX_BODY_BYTES = 10_000;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !log.isDebugEnabled() || !request.getRequestURI().startsWith("/api/");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        var cachedRequest = new ContentCachingRequestWrapper(request, MAX_BODY_BYTES);
        var cachedResponse = new ContentCachingResponseWrapper(response);
        long start = System.currentTimeMillis();
        try {
            chain.doFilter(cachedRequest, cachedResponse);
        } finally {
            String query = request.getQueryString() == null ? "" : "?" + request.getQueryString();
            log.debug("""

                    --> {} {}{}
                        request body:  {}
                    <-- {} ({} ms)
                        response body: {}""",
                    request.getMethod(), request.getRequestURI(), query,
                    body(cachedRequest.getContentAsByteArray()),
                    cachedResponse.getStatus(), System.currentTimeMillis() - start,
                    body(cachedResponse.getContentAsByteArray()));
            cachedResponse.copyBodyToResponse();
        }
    }

    private static String body(byte[] bytes) {
        return bytes.length == 0 ? "<empty>" : new String(bytes, StandardCharsets.UTF_8);
    }
}
