package com.park.utmstack.domain.network_scan;


import com.park.utmstack.domain.UtmAssetMetrics;
import com.park.utmstack.domain.collector.UtmCollector;
import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * A UtmAssetGroup.
 */
@Entity
@Data
@Table(name = "utm_asset_group")
public class UtmAssetGroup implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    @Column(name = "id", columnDefinition = "uuid", updatable = false, nullable = false)
    private UUID id;

    @NotNull
    @Size(max = 100)
    @Column(name = "group_name", length = 100, nullable = false, unique = true)
    private String groupName;

    @Column(name = "group_description")
    private String groupDescription;

    @Column(name = "created_date")
    private Instant createdDate;

    @Transient
    private List<UtmAssetMetrics> metrics;

    @Transient
    private List<UtmNetworkScan> assets = new ArrayList<>();

    @Transient
    private List<UtmCollector> collectors = new ArrayList<>();

    private String type;


    public UtmAssetGroup groupName(String groupName) {
        this.groupName = groupName;
        return this;
    }


    public UtmAssetGroup groupDescription(String groupDescription) {
        this.groupDescription = groupDescription;
        return this;
    }
}
