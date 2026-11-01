package com.thedndpub.data.dto.item.use;

public record CircleArea(String shape, Double radiusFeet, String centeredOn) implements ItemAreaGeometry {
}
