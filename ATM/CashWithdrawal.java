package ATM;

class CashWithdrawal implements ATMOperation {
    private final double amount;

    public CashWithdrawal(double amount) {
        this.amount = amount;
    }

    @Override
    public void perform(Account account, ATMInventory inventory) {
        if (!inventory.canDispense(amount)) {
            throw new RuntimeException("ATM cash unavailable");
        }
        account.debit(amount);
        inventory.dispenseCash(amount);
    }

    @Override
    public TransactionType getType() {
        return TransactionType.WITHDRAWAL;
    }
}

