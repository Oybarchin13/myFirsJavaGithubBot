package uz.pdp.converterbot.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CurrencyResponse {

    private Long id;
    @JsonProperty("Code")
    private String code;

    @JsonProperty("Ccy")
    private String name;

    @JsonProperty("CcyNm_UZC")
    private String nameUzc;

    @JsonProperty("CcyNm_UZ")
    private String nameUz;

    @JsonProperty("CcyNm_EN")
    private String nameEn;

    @JsonProperty("CcyNm_RU")
    private String nameRu;

    @JsonProperty("Rate")
    private String rate;

    @JsonProperty("Diff")
    private String difference;

    @JsonProperty("Date")
    private String date;



}
