package com.park.utmstack.service.dto.network_scan;

import com.park.utmstack.domain.network_scan.UtmAssetGroup;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Data
public class AssetGroupDTO {
    private UUID id;
    private String groupName;
    private String groupDescription;
    private Instant createdDate;
    private int assetsCount = 0;
    private Map<String, Long> metrics;

    public AssetGroupDTO() {
    }

    public AssetGroupDTO(UtmAssetGroup group) {
        this.id = group.getId();
        this.groupName = group.getGroupName();
        this.groupDescription = group.getGroupDescription();
        this.createdDate = group.getCreatedDate();
        this.assetsCount = group.getAssets().size();

        if (!CollectionUtils.isEmpty(group.getMetrics())) {
            this.metrics = new HashMap<>();
            group.getMetrics().forEach(metric -> {
                metrics.putIfAbsent(metric.getMetric(), 0L);
                metrics.put(metric.getMetric(), metrics.get(metric.getMetric()) + metric.getAmount());
            });
        }
    }
}
