package factory;

public class UserPayloadBuilder {
    private String name;
    private String email;

    public UserPayloadBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public UserPayloadBuilder withEmail(String email) {
        this.email = email;
        return this;
    }

    public String build() {
        return String.format("{\"name\":\"%s\",\"email\":\"%s\"}", name, email);
    }
}//