package AccountFolder;

public class Card {
    

    private String cardNumber;
    private String cardYear;
    private String cardCode;

    public Card(String cardNumber, String cardYear, String cardCode) {
        this.cardNumber = cardNumber;
        this.cardYear = cardYear;
        this.cardCode = cardCode;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardYear() {
        return cardYear;
    }

    public void setCardYear(String cardYear) {
        this.cardYear = cardYear;
    }

    public String getCardCode() {
        return cardCode;
    }

    public void setCardCode(String cardCode) {
        this.cardCode = cardCode;
    }
    
    @Override
    public String toString() {
        return "Card{" +
                "cardNumber='" + cardNumber + '\'' +
                ", cardYear='" + cardYear + '\'' +
                ", cardCode='" + cardCode + '\'' +
                '}';
    }
}
