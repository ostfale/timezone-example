package de.ostfale.qk;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

import java.time.OffsetDateTime;

/**
 * Why OffsetDateTime?
 * Because it includes the UTC offset, making it perfect for storing consistent time-based values across multiple zones.
 */

@Entity
public class Event extends PanacheEntity {
    public String name;
    public OffsetDateTime eventTimestamp;
}
