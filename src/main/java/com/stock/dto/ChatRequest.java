//package com.stock.dto;
//
//import java.util.List;
//
//public class ChatRequest {
//    private String model = "gpt-3.5-turbo";
//    private List<Message> messages;
//
//    // No-arg constructor
//    public ChatRequest() {
//    }
//
//    public ChatRequest(List<Message> messages) {
//        this.messages = messages;
//    }
//
//    public String getModel() {
//        return model;
//    }
//
//    public void setModel(String model) {
//        this.model = model;
//    }
//
//    public List<Message> getMessages() {
//        return messages;
//    }
//
//    public void setMessages(List<Message> messages) {
//        this.messages = messages;
//    }
//
//    public static class Message {
//        private String role;
//        private String content;
//
//        // No-arg constructor
//        public Message() {
//        }
//
//        public Message(String role, String content) {
//            this.role = role;
//            this.content = content;
//        }
//
//        public String getRole() {
//            return role;
//        }
//
//        public void setRole(String role) {
//            this.role = role;
//        }
//
//        public String getContent() {
//            return content;
//        }
//
//        public void setContent(String content) {
//            this.content = content;
//        }
//    }
//}
package com.stock.dto;

public class ChatRequest {
    private String message;

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
