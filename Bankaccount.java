
class BankAccount:
def __init__(self, owner, balance=0.0):
self.owner = owner
self.balance = balance

def deposit(self, amount):
        try:
        if amount <= 0:
raise ValueError("Deposit amount must be positive.")
self.balance += amount
print(f"✅ {amount} deposited successfully. Current balance: {self.balance}")
except ValueError as e:
print(f"❌ Error: {e}")

def withdraw(self, amount):
        try:
        if amount <= 0:
raise ValueError("Withdrawal amount must be positive.")
            if amount > self.balance:
raise ValueError("Insufficient funds.")
self.balance -= amount
print(f"✅ {amount} withdrawn successfully. Current balance: {self.balance}")
except ValueError as e:
print(f"❌ Error: {e}")

def check_balance(self):
print(f"💰 Current balance: {self.balance}")


# --- Main Program ---
        try:
name = input("Enter account holder name: ")
initial_balance = float(input("Enter initial balance: "))
account = BankAccount(name, initial_balance)

    while True:
print("\n--- Banking Menu ---")
print("1. Deposit")
print("2. Withdraw")
print("3. Check Balance")
print("4. Exit")

        try:
choice = int(input("Enter your choice: "))
        if choice == 1:
amount = float(input("Enter deposit amount: "))
        account.deposit(amount)
elif choice == 2:
amount = float(input("Enter withdrawal amount: "))
        account.withdraw(amount)
elif choice == 3:
        account.check_balance()
elif choice == 4:
print("👋 Thank you for banking with us!")
                break
                        else:
print("❌ Invalid choice. Please select 1-4.")
except ValueError:
print("❌ Invalid input. Please enter a number.")

except ValueError:
print("❌ Error: Initial balance must be a number.")

