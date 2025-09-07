package TradeMeAPIs.Models.ListAnItem.Response;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListingItemResultResponse {

    @JsonProperty("Success")
    private Boolean Success;

    @JsonProperty("Description")
    public String Description;

    @JsonProperty("ListingId")
    public Long ListingId;

    @JsonProperty("ErrorDescription")
    public String ErrorDescription;
}

