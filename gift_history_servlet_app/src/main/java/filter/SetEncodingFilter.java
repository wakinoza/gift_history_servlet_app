package filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet Filter implementation class SetEncodingFilter
 */
@WebFilter("/*")
public class SetEncodingFilter extends HttpFilter {

  /**
   * @see Filter#doFilter(HttpServletRequest, HttpServletResponse, FilterChain)
   */
  public void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
      throws IOException, ServletException {
    response.setCharacterEncoding("UTF-8");
    response.setContentType("text/html, charset=UTF-8");
    chain.doFilter(request, response);
  }

}
