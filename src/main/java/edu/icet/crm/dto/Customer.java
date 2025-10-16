package edu.icet.crm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Customer {
    private Integer id;
    private String firstName;
    private String lastName;
    private String gender;
    private String dob;
    private String address;
    private String contact;
    private String email;
}
