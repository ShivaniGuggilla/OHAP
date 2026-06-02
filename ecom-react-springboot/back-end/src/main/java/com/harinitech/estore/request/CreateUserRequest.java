package com.harinitech.estore.request;


import lombok.Data;

import java.util.List;

import com.harinitech.estore.model.Address;

@Data
public class CreateUserRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private List<Address> addressList;
}
