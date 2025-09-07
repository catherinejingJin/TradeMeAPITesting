package TradeMeAPIs.Models.ListAnItem.Request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListingItemRequest {
    @JsonProperty("Category")
    private String category;

    @JsonProperty("Description")
    private List<String> description;

    @JsonProperty("StartPrice")
    private String startPrice;

    @JsonProperty("ReservePrice")
    private String reservePrice;

    @JsonProperty("Duration")
    private String duration;

    @JsonProperty("Pickup")
    private String pickup;

    @JsonProperty("IsBrandNew")
    private String isBrandNew;

    @JsonProperty("ShippingOptions")
    private List<ShippingOption> shippingOptions;

    @JsonProperty("PaymentMethods")
    private List<Integer> paymentMethods;

    @JsonProperty("Attributes")
    private List<Attribute> attributes;

}
