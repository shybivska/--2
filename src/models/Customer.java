package models; // Оголошуємо пакет 'models'. Це як тека, що групує класи-моделі.

// Оголошуємо публічний клас Customer. 'public' означає, що він доступний з будь-якого іншого пакету.
public class Customer {
    // Поля оголошені як 'private'
    // Доступ до них можливий тільки через спеціальні методи (геттери та сеттери).
    private int id;                 // Унікальний ідентифікатор покупця
    private String prizvyshche;     // Прізвище
    private String imia;            // Ім'я
    private String pobatkovi;       // По батькові
    private String adres;           // Адреса
    private String nomerKarty;      // Номер кредитної картки
    private double balans;          // Баланс на рахунку

    // Конструктор - метод, що викликається при створенні нового об'єкта (new Customer(...)).
    // Він ініціалізує поля об'єкта значеннями, переданими в параметрах.
    public Customer(int id, String prizvyshche, String imia, String pobatkovi, String adres, String nomerKarty, double balans) {
        // 'this' вказує на поле поточного об'єкта,
        // щоб відрізнити його від параметра з таким самим іменем.
        this.id = id;
        this.prizvyshche = prizvyshche;
        this.imia = imia;
        this.pobatkovi = pobatkovi;
        this.adres = adres;
        this.nomerKarty = nomerKarty;
        this.balans = balans;
    }

    // Геттери (get) дозволяють отримати (прочитати) значення приватних полів з інших класів.
    public int getId() { return id; }
    public String getPrizvyshche() { return prizvyshche; }
    public String getImia() { return imia; }
    public String getPobatkovi() { return pobatkovi; }
    public String getAdres() { return adres; }
    public String getNomerKarty() { return nomerKarty; }
    public double getBalans() { return balans; }

    // Сеттери (set) дозволяють змінити значення приватних полів.
    public void setBalans(double balans) { this.balans = balans; }

    // Перевизначаємо метод toString(), успадкований від класу Object.
    // @Override - анотація, що підтверджує, що ми перевизначаємо метод, а не створюємо новий.
    @Override
    public String toString() {
        // Цей метод повертає зручний для читання текстовий опис об’єкта.
        // Він автоматично викликається при спробі вивести об'єкт на екран (System.out.println(customerObject)).
        return "ID: " + id +
                ", ПІБ: " + prizvyshche + " " + imia + " " + pobatkovi +
                ", Адреса: " + adres +
                ", Картка: " + nomerKarty +
                ", Баланс: " + String.format("%.2f", balans) + " грн";
    }

    // Метод для форматування даних об'єкта у рядок для запису у файл (формат CSV).
    public String toFileFormat() {
        // Повертає рядок, де поля розділені комами, що зручно для подальшого зчитування.
        return id + "," + prizvyshche + "," + imia + "," + pobatkovi + "," + adres + "," + nomerKarty + "," + balans;
    }
}