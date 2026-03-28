package pl.websocket.server.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.websocket.server.model.ChatRoom;
@Repository
public interface ChatRoomRepo extends JpaRepository<ChatRoom, Long> {
}
