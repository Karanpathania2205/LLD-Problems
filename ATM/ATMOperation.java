package ATM;

interface ATMOperation {
    void perform(Account account, ATMInventory inventory);
    TransactionType getType();
}

