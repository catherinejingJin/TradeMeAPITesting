package TradeMeAPIs.Models.ListAnItem.Request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShippingOption {
    @JsonProperty("Type")
    private String type;

    @JsonProperty("Price")
    private String price;

    @JsonProperty("Method")
    private String method;
}
