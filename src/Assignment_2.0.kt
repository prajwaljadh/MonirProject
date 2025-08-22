open class BankAccount(
    public var accountHolderName: String,
    internal var bankName: String,
    private var balance: Double
) {
    // Protected function: accessible in subclass
    protected fun showBalance(): Double {
        return balance
    }
}
