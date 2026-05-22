package com.Grimorium.grimorium_api.models.response;

// @Data
// @AllArgsConstructor
// @NoArgsConstructor
public class MessageResponse {

    public static final String SUCCESS = "Success.";
    public static final String ERROR = "Error processing request.";
    public static final String UNAUTHORIZED = "Invalid or missing Authorization header";
    public static final String INTERNAL_SERVER_ERROR = "An unexpected error occurred.";

    private String message;

    public MessageResponse(String message) {
        this.message = message;
    }

    public MessageResponse() {
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
