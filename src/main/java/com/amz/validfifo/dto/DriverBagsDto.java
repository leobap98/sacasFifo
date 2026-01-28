package com.amz.validfifo.dto;

import lombok.Builder;

@Builder
public record DriverBagsDto(
        String driverId,
        Long[] bags
) {
}
