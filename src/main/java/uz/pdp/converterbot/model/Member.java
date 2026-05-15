package uz.pdp.converterbot.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@Document("members")
public class Member {
    @Id
    private String id;
    private String name;
    private String phone;
    private String chatId;
    private Currency from = Currency.USD;
    private Currency to = Currency.UZS;
    private LocalDateTime createdAt;
    private LocalDateTime updateAt;
}
