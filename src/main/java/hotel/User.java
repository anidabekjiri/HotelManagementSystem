package hotel;

public class User {

    private int userId;
    private String name;
    private String role;

    public User(int userId, String name, String role) {
        this.userId = userId;
        this.name = name;
        this.role = role;
    }

    public String buildGreeting(char[] template) {
        StringBuilder sb = new StringBuilder();
        for (char c : template) {
            if (c == '*') {
                sb.append(Character.toUpperCase(role.charAt(0)));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getRole() { return role; }

    @Override
    public String toString() {
        return "User{userId=" + userId + ", name='" + name + "', role='" + role + "'}";
    }
}