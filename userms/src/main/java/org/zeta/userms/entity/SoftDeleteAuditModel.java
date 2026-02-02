package org.zeta.userms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import org.zeta.userms.constants.ColumnNamesConstants;

import java.time.LocalDateTime;

@MappedSuperclass
public abstract class SoftDeleteAuditModel extends AuditModel {

    @Column(name = ColumnNamesConstants.DELETED_AT)
    private LocalDateTime deletedAt;

    public boolean isDeleted() {
        return deletedAt != null;
    }

    public void softDelete(String user) {
        this.deletedAt = LocalDateTime.now();
    }

    public void restore() {
        this.deletedAt = null;
    }
}
