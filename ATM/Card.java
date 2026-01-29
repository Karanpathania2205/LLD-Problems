package ATM;

class Card {
    private final String cardNumber;
    private final CardType cardType;
    private final String hashedPin;
    private final Account linkedAccount;

    public Card(String cardNumber, CardType cardType, String hashedPin, Account account) {
        this.cardNumber = cardNumber;
        this.cardType = cardType;
        this.hashedPin = hashedPin;
        this.linkedAccount = account;
    }

    public boolean validatePin(String enteredPin) {
        return hashedPin.equals(hash(enteredPin)); // mock hashing
    }

    public Account getLinkedAccount() {
        return linkedAccount;
    }

    private String hash(String pin) {
        return pin; // simplified for interview
    }
}

