package com.cubingclub.mail.CCK_Mail.Controller;

import com.cubingclub.mail.CCK_Mail.DTO.MailMessage;
import com.cubingclub.mail.CCK_Mail.Service.MailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/mail")
public class MailController {
    private final MailService mailService;
    @PostMapping("/send")
    public ResponseEntity<?> SignupMailSend(@Valid @RequestBody MailMessage emailDto){
        log.info("Email request created");
        log.info("Email request address :"+emailDto.getEmail());
        mailService.mailSend("cubingclubkorea@gmail.com", emailDto.getEmail(), emailDto.getTitle(), emailDto.getContent());
        return ResponseEntity.ok().build();
    }
}
