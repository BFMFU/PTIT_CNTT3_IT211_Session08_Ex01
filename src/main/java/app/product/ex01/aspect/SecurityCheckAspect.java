package app.product.ex01.aspect;

import app.product.ex01.exception.SecurityException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import static java.util.Objects.requireNonNull;

@Aspect
@Component
public class SecurityCheckAspect {

    @Before("execution(void app.product.ex01.service.ProductService.deleteProduct(Long))")
    public void checkDeletePermission(JoinPoint joinPoint) {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (attributes != null) {
            String role = attributes.getRequest().getHeader("X-Role");
            String username = attributes.getRequest().getHeader("X-User");

            if (!"ADMIN".equals(role)) {
                throw new SecurityException("Người dùng [" + username + "] với quyền [" + role + "] không được phép xóa sản phẩm. Chỉ ADMIN mới có quyền này.");
            }

            System.out.println("[SecurityCheck] Người dùng ADMIN [" + username + "] được phép thực hiện thao tác xóa sản phẩm.");
        }
    }
}

