package com.example.SPRING_JWT_DEMO.dto;

import lombok.*;

@Getter
@Setter
@Data
public class AssetDTO {
private Long assetId;
private String assetName;
    public AssetDTO(Long assetId,String assetName) {
        this.assetName = assetName;
        this.assetId = assetId;
    }
}
