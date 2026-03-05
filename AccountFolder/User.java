package AccountFolder;

public class User {
    private String username;
    private String password;
    private String email;
    private Card card;

    public User(String username, String password, String email, Card card) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.card = card;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public Card getCard() {
        return card;
    }
    public void setCard(Card card) {
        this.card = card;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                ", card=" + card +
                '}';


}    }    

