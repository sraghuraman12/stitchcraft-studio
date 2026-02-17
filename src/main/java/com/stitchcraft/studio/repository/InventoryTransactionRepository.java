package com.stitchcraft.studio.repository;

import com.stitchcraft.studio.model.InventoryTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryTransactionRepository extends JpaRepository<InventoryTransaction, Long> {

    List<InventoryTransaction> findByItemTypeAndItemId(String itemType, Long itemId);

    List<InventoryTransaction> findByTransactionType(String transactionType);

    List<InventoryTransaction> findByReferenceTypeAndReferenceId(String referenceType, Long referenceId);
}
