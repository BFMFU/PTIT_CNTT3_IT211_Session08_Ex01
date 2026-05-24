package app.product.ex01.aspect;

import app.product.ex01.model.entity.InventoryLog;
import app.product.ex01.repository.InventoryLogRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;

import static java.util.Objects.requireNonNull;

@Aspect
@Component
public class ActivityLoggingAspect {

    private final InventoryLogRepository inventoryLogRepository;

    public ActivityLoggingAspect(InventoryLogRepository inventoryLogRepository) {
        this.inventoryLogRepository = inventoryLogRepository;
    }

    @AfterReturning("execution(void app.product.ex01.service.ProductService.stockIn(String, Integer))")
    public void logStockIn(JoinPoint joinPoint) {
        String sku = (String) joinPoint.getArgs()[0];
        Integer quantity = (Integer) joinPoint.getArgs()[1];

        String username = getUsernameFromHeader();

        String detail = "[" + LocalDateTime.now() + "] - User: " + username + " performed STOCK_IN successfully. Quantity changed: +" + quantity + " for SKU: " + sku;

        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction("STOCK_IN");
        log.setDetail(detail);

        inventoryLogRepository.save(log);

        System.out.println("[ActivityLogging] " + detail);
    }

    @AfterReturning("execution(void app.product.ex01.service.ProductService.stockOut(String, Integer))")
    public void logStockOut(JoinPoint joinPoint) {
        String sku = (String) joinPoint.getArgs()[0];
        Integer quantity = (Integer) joinPoint.getArgs()[1];

        String username = getUsernameFromHeader();

        String detail = "[" + LocalDateTime.now() + "] - User: " + username + " performed STOCK_OUT successfully. Quantity changed: -" + quantity + " for SKU: " + sku;

        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction("STOCK_OUT");
        log.setDetail(detail);

        inventoryLogRepository.save(log);

        System.out.println("[ActivityLogging] " + detail);
    }

    private String getUsernameFromHeader() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            return attributes.getRequest().getHeader("X-User");
        }
        return "UNKNOWN";
    }
}

