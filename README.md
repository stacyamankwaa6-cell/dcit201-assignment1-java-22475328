# dcit201-assignment1-java-22475328

## Question 1: Mobile Money Wallet
There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules.
There is no getPin() because the PIN is secret. The wallet checks it itself.
If balance were public, any code could change it without a PIN, limit check or transaction record.