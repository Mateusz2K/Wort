package pl.websocket.server.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.websocket.server.model.ChatRoom;
import pl.websocket.server.model.Message;

import java.util.List;

public interface MessageRepo extends JpaRepository<Message, Long> {
    List<Message> findByChatRoomOrderByTimestampAsc(ChatRoom chatRoom);
}
