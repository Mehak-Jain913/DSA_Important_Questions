enum Warnings {
    Success(200, "Operation completed successfully"), PageNotFound(404, "The requested page was not Found"),
    ServerError(500, "Internal Server Error"), BadRequest(400, "Bad Request"), Unauthorized(401, "Unauthorized Access");

    private final int code;
    private final String message;

    Warnings(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}

public class EnumCode {
    public static void main(String[] args) {
        Warnings warning = Warnings.PageNotFound;
        System.out.println("Code: " + warning.getCode() + ", Message: " + warning.getMessage());
    }
}