//package com.stock.dto;
//
//import java.util.List;
//
//public class ChatResponse {
//    private List<Choice> choices;
//
//    // No-arg constructor
//    public ChatResponse() {
//    }
//
//    public List<Choice> getChoices() {
//        return choices;
//    }
//
//    public void setChoices(List<Choice> choices) {
//        this.choices = choices;
//    }
//
//    public static class Choice {
//        private Message message;
//
//        // No-arg constructor
//        public Choice() {
//        }
//
//        public Message getMessage() {
//            return message;
//        }
//
//        public void setMessage(Message message) {
//            this.message = message;
//        }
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

public class ChatResponse {
    private String reply;

    public ChatResponse(String reply) {
        this.reply = reply;
    }

    public String getReply() { return reply; }
    public void setReply(String reply) { this.reply = reply; }
}
