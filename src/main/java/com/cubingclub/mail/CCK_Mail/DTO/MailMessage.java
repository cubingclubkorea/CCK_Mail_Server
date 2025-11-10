package com.cubingclub.mail.CCK_Mail.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MailMessage {
    @Email
    @NotEmpty
    private String email;
    private String title;
    private String content;
}
