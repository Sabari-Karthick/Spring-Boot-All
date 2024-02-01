package com.batman.comp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BillGenerator {
  @Value("#{3*items.parottaPrice+items.omlettePrice+items.chillychickenPrice}")	
  private Double billAmount;
  @Value("Sevent Taste")
  private String hotelName;
  @Autowired
  private ItemsInfo info;
@Override
public String toString() {
	return "BillGenerator [billAmount=" + billAmount + ", hotelName=" + hotelName + ", info=" + info + "]";
}
public Double getBillAmount() {
	return billAmount;
}
public void setBillAmount(Double billAmount) {
	this.billAmount = billAmount;
}
public String getHotelName() {
	return hotelName;
}
public void setHotelName(String hotelName) {
	this.hotelName = hotelName;
}
public ItemsInfo getInfo() {
	return info;
}
public void setInfo(ItemsInfo info) {
	this.info = info;
}
  
  
}
