package io.ethertale.webshopapp2.Web.DTO;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SellerRegisterDTO {
    private String name;
    private String email;
    private String password;
    private String phone;
}
