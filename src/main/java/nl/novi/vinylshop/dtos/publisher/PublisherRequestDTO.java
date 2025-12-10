package nl.novi.vinylshop.dtos.publisher;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;

public class PublisherRequestDTO {

    @NotNull(message = "Name cannot be empty")
    @Max(value = 50, message = "Name cannot be longer than 50 characters")
    private String name;
    private String address;
    private String contactDetails;

    public String getName() {
        return name;
    }

    public void setName() {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress() {
        this.address = address;
    }

    public String getContactDetails() {
        return contactDetails;
    }

    public void setContactDetails() {
        this.contactDetails = contactDetails;
    }
}



