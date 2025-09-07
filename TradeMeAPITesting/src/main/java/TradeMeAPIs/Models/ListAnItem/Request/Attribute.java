package TradeMeAPIs.Models.ListAnItem.Request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Attribute {
    @JsonProperty("Name")
    private String name;

    @JsonProperty("Value")
    private String value;
}
