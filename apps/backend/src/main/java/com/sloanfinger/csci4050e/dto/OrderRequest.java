package com.sloanfinger.csci4050e.dto;

import com.sloanfinger.csci4050e.dto.CreateAccountRequest.AddressDto;
import com.sloanfinger.csci4050e.dto.CreateAccountRequest.PaymentCardDto;
import com.sloanfinger.csci4050e.model.Address;
import com.sloanfinger.csci4050e.model.PaymentCard;
import com.sloanfinger.csci4050e.model.Promotion;

public class OrderRequest {
   private Address address;
   private PaymentCard paymentCard;
   private AddressDto addressDto;
   private PaymentCardDto paymentCardDto;
   private Promotion promoCode;
    
    public boolean isChangingAddress() {
        if (address != null) {
            return true;
        }
        return false;
    }

    public AddressDto getAddressDto() {
        return this.addressDto;
    }

    public Address getAddress() {
        return this.address;
    }

    public boolean isAddingPayment() {
        if (paymentCard != null) {
            return true;
        }
        return false;
    }

    public PaymentCardDto getPaymentCardDto() {
        return this.paymentCardDto;
    }

    public PaymentCard getPaymentCard() {
        return this.paymentCard;
    }

    public Promotion getPromotion() {
        return this.promoCode;
    }
}
