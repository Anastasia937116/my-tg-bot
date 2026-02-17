import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.skillfactorydemo.tgbot.TgBotApplication;
import ru.skillfactorydemo.tgbot.models.ActiveChatRepository;

import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest(classes = TgBotApplication.class)
class TgBotApplicationTests {

    @Autowired
    private ActiveChatRepository activeChatRepository;

    @Test
    void contextLoads() {
    }

    @Test
    void dataSqlShouldInsertData() {
        assertFalse(activeChatRepository.findAll().isEmpty());
    }
}
