import java.time.LocalDateTime;

public class BankAccount {
    // Поля класса
    private String ownerName;        // имя владельца
    private int balance;             // баланс (целочисленный)
    private LocalDateTime openingDate; // дата открытия
    private boolean isLocked;         // флаг блокировки счета

    // Конструктор принимает только имя владельца, остальные поля инициализируются
    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;                          // начальный баланс 0
        this.openingDate = LocalDateTime.now();    // текущая дата и время
        this.isLocked = false;                      // счет не заблокирован
    }

    // Метод пополнения счета
    public boolean deposit(int amount) {
        // Проверяем, что счет не заблокирован и сумма положительная
        if (isLocked || amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    // Метод снятия денег
    public boolean withdraw(int amount) {
        // Проверяем: счет не заблокирован, сумма > 0, достаточно средств
        if (isLocked || amount <= 0 || balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    // Метод перевода денег на другой счет
    public boolean transfer(BankAccount otherAccount, int amount) {
        // Проверяем, что другой счет не null и не равен текущему (необязательно, но полезно)
        if (otherAccount == null || otherAccount == this) {
            return false;
        }
        // Проверяем, что счет не заблокирован, сумма > 0, достаточно средств
        if (isLocked || amount <= 0 || balance < amount) {
            return false;
        }
        // Снимаем с текущего счета и зачисляем на другой
        balance -= amount;
        otherAccount.balance += amount;
        return true;
    }

    // Геттеры для проверки состояния (необязательно, но удобно для теста)
    public String getOwnerName() {
        return ownerName;
    }

    public int getBalance() {
        return balance;
    }

    public LocalDateTime getOpeningDate() {
        return openingDate;
    }

    public boolean isLocked() {
        return isLocked;
    }

    // Дополнительный метод для блокировки/разблокировки (для теста)
    public void setLocked(boolean locked) {
        isLocked = locked;
    }

    // Простой тест работы методов
    public static void main(String[] args) {
        // Создаем два счета
        BankAccount account1 = new BankAccount("Иван Петров");
        BankAccount account2 = new BankAccount("Мария Сидорова");

        // Пополняем первый счет
        System.out.println("Пополнение счета Ивана на 1000: " + account1.deposit(1000));
        System.out.println("Баланс Ивана: " + account1.getBalance());

        // Пытаемся снять 500
        System.out.println("Снятие 500 со счета Ивана: " + account1.withdraw(500));
        System.out.println("Баланс Ивана после снятия: " + account1.getBalance());

        // Переводим 200 с Ивана на Марию
        System.out.println("Перевод 200 с Ивана на Марию: " + account1.transfer(account2, 200));
        System.out.println("Баланс Ивана: " + account1.getBalance());
        System.out.println("Баланс Марии: " + account2.getBalance());

        // Пытаемся перевести больше, чем есть
        System.out.println("Перевод 1000 с Ивана на Марию: " + account1.transfer(account2, 1000));
        System.out.println("Баланс Ивана: " + account1.getBalance());
        System.out.println("Баланс Марии: " + account2.getBalance());

        // Блокируем счет Ивана и пробуем операции
        account1.setLocked(true);
        System.out.println("Счет Ивана заблокирован.");
        System.out.println("Пополнение заблокированного счета: " + account1.deposit(500));
        System.out.println("Снятие с заблокированного счета: " + account1.withdraw(100));
        System.out.println("Перевод с заблокированного счета: " + account1.transfer(account2, 50));
        System.out.println("Баланс Ивана остался: " + account1.getBalance());
    }
}