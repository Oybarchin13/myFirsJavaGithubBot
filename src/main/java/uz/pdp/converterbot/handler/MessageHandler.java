package uz.pdp.converterbot.handler;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import uz.pdp.converterbot.TelegramServices;

@Component
public class MessageHandler {

    private final TelegramServices telegramServices;

    public MessageHandler(TelegramServices telegramServices) {
        this.telegramServices = telegramServices;
    }

    public void handle(Message message){
        String chatId = message.getChatId().toString();
        String text = message.getText();

        if("/start".equals(text)){
            telegramServices.sendWelcome(message);
        }else if(text != null && text.matches("\\d+")){
            telegramServices.sendConvertResult(text, chatId);
        }
        else if ("/settings".equals(text)) {
            telegramServices.sendSettings(chatId);

        }
        else {
            telegramServices.deleteMessage(message.getMessageId(), chatId);
        }

    }



}
