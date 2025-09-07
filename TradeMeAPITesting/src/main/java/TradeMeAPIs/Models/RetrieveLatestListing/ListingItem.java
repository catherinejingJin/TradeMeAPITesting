package TradeMeAPIs.Models.RetrieveLatestListing;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListingItem {

    @JsonProperty("__type")
    public String type;

    @JsonProperty("ListingId")
    public Long listingId;

    @JsonProperty("Title")
    public String title;

    @JsonProperty("Category")
    public String category;

    @JsonProperty("StartPrice")
    public Double startPrice;

    @JsonProperty("StartDate")
    public String startDate;

    @JsonProperty("EndDate")
    public String endDate;

    @JsonProperty("IsFeatured")
    public Boolean isFeatured;

    @JsonProperty("HasGallery")
    public Boolean hasGallery;

    @JsonProperty("CategoryPath")
    public String categoryPath;

    @JsonProperty("PictureHref")
    public String pictureHref;

    @JsonProperty("Region")
    public String region;

    @JsonProperty("Suburb")
    public String suburb;

    @JsonProperty("IsClassified")
    public Boolean isClassified;

    @JsonProperty("PriceDisplay")
    public String priceDisplay;

    @JsonProperty("GeographicLocation")
    public GeographicLocation geographicLocation;

    @JsonProperty("PhotoUrls")
    public List<String> photoUrls;

    @JsonProperty("AdditionalData")
    public AdditionalData additionalData;

    @JsonProperty("MemberId")
    public Long memberId;

    @JsonProperty("Address")
    public String address;

    @JsonProperty("Bathrooms")
    public Integer bathrooms;

    @JsonProperty("BuyNowPrice")
    public Double buyNowPrice;

    @JsonProperty("HasBuyNow")
    public Boolean hasBuyNow;

    @JsonProperty("IsNew")
    public Boolean isNew;

}
