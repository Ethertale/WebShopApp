package io.ethertale.webshopapp2.Web.DTO;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SellerLoginDTO {
    private String email;
    private String password;
}
