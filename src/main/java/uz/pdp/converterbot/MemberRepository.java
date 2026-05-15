package uz.pdp.converterbot;

import org.springframework.data.mongodb.repository.MongoRepository;
import uz.pdp.converterbot.model.Member;

import java.util.Optional;

public interface MemberRepository  extends MongoRepository<Member, String> {
    Optional<Member> findByChatId(String chatId);
}
