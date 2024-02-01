package com.batman.comp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("items")
public class ItemsInfo {
	@Value("${item.parottaPrice}")
	public float parottaPrice;
	@Value("${item.omlettePrice}")
	public float omlettePrice;
	@Value("${item.chillychickenPrice}")
	public float chillychickenPrice;
	@Override
	public String toString() {
		return "ItemsInfo [parottaPrice=" + parottaPrice + ", omlettePrice=" + omlettePrice + ", chillychickenPrice="
				+ chillychickenPrice + "]";
	}

}
