package app.product.ex01.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceTrackingAspect {

    @Around("execution(app.product.ex01.service.ProductService.ProductInventoryResponse app.product.ex01.service.ProductService.inspectInventory())")
    public Object trackPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        System.out.println("[PerformanceTracking] Hàm inspectInventory() thực thi trong " + executionTime + " mili-giây.");

        return result;
    }
}

