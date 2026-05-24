package com.example.session08_tr211_bai2.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BookingRequest {
    @NotNull(message = "Flight ID không được null")
    private Long flightId;

    @NotBlank(message = "Tên hành khách không được để trống")
    private String passengerName;

}