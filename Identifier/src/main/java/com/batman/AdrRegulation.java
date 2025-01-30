package com.batman;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AdrRegulation {

	enum STATE {
		SOLID("solid"), LIQUID("liquid"), GAS("gas");

		private final String value;

		STATE(String value) {
			this.value = value;
		}

		public String getValue() {
			return value;
		}
	}

	private String adrId;

	private String unNo;

	private String packingGroup;

	private String properShippingName;

	private String psnAdditional;

	private STATE state;
}
