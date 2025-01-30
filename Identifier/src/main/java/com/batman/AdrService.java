package com.batman;

import java.util.Arrays;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;


@Service
public class AdrService {

	private static final String SEPERATOR = "_";

	private static final String NIL = "nil";
	
	private final Set<IdentifierField> identifierFields = Set.of(IdentifierField.STATE);

	private enum IdentifierField {
        UN_NO(adr -> StringUtils.defaultIfBlank(adr.getUnNo(), NIL)),
        PACKING_GROUP(adr -> StringUtils.defaultIfBlank(adr.getPackingGroup(), NIL)),
        PROPER_SHIPPING_NAME(adr -> StringUtils.defaultIfBlank(adr.getProperShippingName(), NIL)),
        PSN_ADDITIONAL(adr -> StringUtils.defaultIfBlank(adr.getPsnAdditional(), NIL)),
        STATE(adr -> adr.getState() != null ? adr.getState().getValue() : NIL);

        private final Function<AdrRegulation, String> extractor;

        IdentifierField(Function<AdrRegulation, String> extractor) {
            this.extractor = extractor;
        }

        public Function<AdrRegulation, String> getExtractor() {
            return extractor;
        }
    }


    public String frameAdrUniqueIdentifier(AdrRegulation adrRegulation, boolean excludeOptionalFields) {
         String identifierString = Arrays.stream(IdentifierField.values())
                .filter(field -> {
                    if (excludeOptionalFields) {
                        return !identifierFields.contains(field);
                    }
                    return false; 
                })
                .map(IdentifierField::getExtractor)
                .map(extractor -> extractor.apply(adrRegulation))
                .collect(Collectors.joining(SEPERATOR));
         return excludeOptionalFields ? identifierString + SEPERATOR : identifierString;
    }

}
