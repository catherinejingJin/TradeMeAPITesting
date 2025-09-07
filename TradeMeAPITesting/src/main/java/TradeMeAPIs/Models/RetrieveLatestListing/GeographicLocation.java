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
public class GeographicLocation {

    @JsonProperty("Latitude")
    public double latitude;

    @JsonProperty("Longitude")
    public double longitude;

    @JsonProperty("Northing")
    public int northing;

    @JsonProperty("Easting")
    public int easting;

    @JsonProperty("Accuracy")
    public Integer accuracy;
}
