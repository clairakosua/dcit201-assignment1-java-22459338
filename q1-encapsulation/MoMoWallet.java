// Name: Clair Akosua Denkyira Oduro
// Student ID: 22459338
// Question: 1


public class MomoWallet{
  private String ownerName;
  private final String phoneNumber;
  private String pin;
  private double balance;
  private double withdrawnToday;
  private int transactionCount;
  public static final double DAILY_LIMIT = 5000.0;

  public MoMoWallet(String ownerName, String phoneNumber, String pin) {
    if (!isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException("Invalid phone number. Must be 10 digits starting with 0.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("Invalid PIN. Must be 4 digits.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

  private boolean isValidPhone(String phone) {
        if (phone == null || phone.length() != 10 || !phone.startsWith("0")) {
            return false;
        }
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private boolean isValidPin(String candidatePin) {
        if (candidatePin == null || candidatePin.length() != 4) {
            return false;
        }
        for (int i = 0; i < candidatePin.length(); i++) {
            if (!Character.isDigit(candidatePin.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance = balance + amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String inputPin) {
        if (inputPin == null || !pin.equals(inputPin)) {
            return false;
        }
        if (amount <= 0 || amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String inputPin) {
        if (to == null || to == this) {
            return false;
        }
        if (!withdraw(amount, inputPin)) {
            return false;
        }
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (oldPin == null || !pin.equals(oldPin)) {
            return false;
        }
        if (!isValidPin(newPin)) {
            return false;
        }
        pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        String firstThree = phoneNumber.substring(0, 3);
        String lastThree = phoneNumber.substring(7);
        return firstThree + "****" + lastThree;
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}
