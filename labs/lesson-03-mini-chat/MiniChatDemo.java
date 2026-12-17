import java.util.ArrayList;
import java.util.List;

public class MiniChatDemo {
    record Message(String role, String content) {}

    public static void main(String[] args) {
        List<Message> fullHistory = new ArrayList<>(List.of(
                new Message("user", "我准备写一篇《Java 线程池实践》文章。"),
                new Message("assistant", "好，我们可以继续讨论这篇文章。")
        ));
        Message secondRoundUser = new Message("user", "刚才说的文章标题是什么？");
        fullHistory.add(secondRoundUser);

        List<Message> latestOnly = List.of(secondRoundUser);

        printMessages("完整历史", fullHistory);
        printMessages("仅最新消息", latestOnly);
    }

    static void printMessages(String label, List<Message> messages) {
        System.out.println(label + ":");
        for (Message message : messages) {
            System.out.printf("%s: %s%n", message.role(), message.content());
        }
        System.out.println("内容长度（String.length）: " + totalContentLength(messages));
        System.out.println();
    }

    static int totalContentLength(List<Message> messages) {
        int total = 0;
        for (Message message : messages) {
            total += message.content().length();
        }
        return total;
    }
}
