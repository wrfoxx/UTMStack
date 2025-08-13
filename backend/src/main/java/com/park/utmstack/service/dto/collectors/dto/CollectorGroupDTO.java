package com.park.utmstack.service.dto.collectors.dto;

import com.park.utmstack.domain.network_scan.UtmAssetGroup;
import lombok.Data;
import org.springframework.util.CollectionUtils;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Data
public class CollectorGroupDTO {
    private UUID id;
    private String groupName;
    private String groupDescription;
    private Instant createdDate;
    private int assetsCount = 0;

    public CollectorGroupDTO() {
    }

    public CollectorGroupDTO(UtmAssetGroup group) {
        this.id = group.getId();
        this.groupName = group.getGroupName();
        this.groupDescription = group.getGroupDescription();
        this.createdDate = group.getCreatedDate();
        this.assetsCount = group.getAssets().size();
    }
}
