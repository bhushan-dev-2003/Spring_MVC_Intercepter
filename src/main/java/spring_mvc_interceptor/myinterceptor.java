package spring_mvc_interceptor;

import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class myinterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

       // System.out.println("This is pre Handle method of Interceptor");

        String parameter = request.getParameter("str");

        // Prevent NullPointerException
        if (parameter != null && parameter.startsWith("d"))
        {
            response.setContentType("text/html");
            response.getWriter().println("<h1 style='color:red'>Request Blocked by Interceptor</h1>");
            return false;  // Stop request
        }

        return true;  // Continue normal flow
    }

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			@Nullable ModelAndView modelAndView) throws Exception {
		
		System.out.println("This is post Handle method of Interceptor");
 		HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
			@Nullable Exception ex) throws Exception {
		System.out.println("This is after Completion method of Interceptor");
		// TODO Auto-generated method stub
		HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
	}
    
    
}
