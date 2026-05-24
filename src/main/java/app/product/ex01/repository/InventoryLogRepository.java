package app.product.ex01.repository;

import app.product.ex01.model.entity.InventoryLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryLogRepository extends JpaRepository<InventoryLog,Long> {
}
