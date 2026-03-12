package hk.ljx.aiagent;

import cn.hutool.core.lang.UUID;
import hk.ljx.aiagent.app.LoveApp;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AiAgentApplicationTests {

    @Resource
    private LoveApp loveApp;

    /**
     * 测试恋爱大师
     */
    @Test
    void LoveAppTest() {
        // 指定UUID 作为用户ID
        String userId = UUID.randomUUID().toString();
        // 第一轮
        String chat = loveApp.doChat("你好我是fish", userId);
        Assertions.assertNotNull(chat);
        // 第二轮
        chat = loveApp.doChat("你叫什么名字", userId);
        Assertions.assertNotNull(chat);
        // 第三轮
        chat = loveApp.doChat("我叫什么名字", userId);
        Assertions.assertNotNull(chat);
    }

    /**
     * 测试恋爱报告
     */
    @Test
    void LoveReportTest() {
        // 获取报告
        LoveApp.LoveReport loveReport = loveApp.doChatWithReport("我是小平，我想让我的另一半小丽更爱我", UUID.randomUUID().toString());
        Assertions.assertNotNull(loveReport);
    }

}
