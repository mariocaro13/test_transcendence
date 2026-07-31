package com.transcendence.backend.websocket;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class GameWebSocketHandler extends TextWebSocketHandler {

    private final ObjectMapper mapper = new ObjectMapper();
    private final ConcurrentHashMap<String, WebSocketSession> sessions = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Integer> sessionIds = new ConcurrentHashMap<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        int playerId = nextId.getAndIncrement();
        sessions.put(session.getId(), session);
        sessionIds.put(session.getId(), playerId);

        System.out.printf("Jugador conectado: %d (total: %d)%n", playerId, sessions.size());

        // Confirmar su propio id al jugador
        ObjectNode welcome = mapper.createObjectNode();
        welcome.put("type", "welcome");
        welcome.put("id", playerId);
        session.sendMessage(new TextMessage(mapper.writeValueAsString(welcome)));

        // Avisar a los demás
        ObjectNode joined = mapper.createObjectNode();
        joined.put("type", "player_joined");
        joined.put("id", playerId);
        broadcast(joined.toString(), session);
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        int playerId = sessionIds.get(session.getId());

        ObjectNode node = (ObjectNode) mapper.readTree(message.getPayload());
        node.put("from", playerId);

        broadcast(node.toString(), session);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        Integer playerId = sessionIds.remove(session.getId());
        sessions.remove(session.getId());

        System.out.printf("Jugador desconectado: %s (total: %d)%n", playerId, sessions.size());

        ObjectNode left = mapper.createObjectNode();
        left.put("type", "player_left");
        left.put("id", playerId);
        broadcast(left.toString(), null);
    }

    /**
     * Envía un mensaje a todas las sesiones conectadas, excepto la del emisor (si se indica).
     */
    private void broadcast(String payload, WebSocketSession exclude) {
        sessions.values().forEach(s -> {
            try {
                if ((exclude == null || !s.getId().equals(exclude.getId())) && s.isOpen()) {
                    s.sendMessage(new TextMessage(payload));
                }
            } catch (IOException e) {
                System.out.println("Error enviando mensaje: " + e.getMessage());
            }
        });
    }
}
