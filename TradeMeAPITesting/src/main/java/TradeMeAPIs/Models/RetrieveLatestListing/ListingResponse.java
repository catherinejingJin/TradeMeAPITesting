package TradeMeAPIs.Models.RetrieveLatestListing;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListingResponse {


    @JsonProperty("TotalCount")
    public int TotalCount;

    @JsonProperty("Page")
    public int Page;

    @JsonProperty("PageSize")
    public int PageSize;

    @JsonProperty("List")
    public java.util.List<ListingItem> List;
}
