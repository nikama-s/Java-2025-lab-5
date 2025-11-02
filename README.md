# Лабораторна робота №5: Наслідування та поліморфізм

## Опис проєкту

Проєкт реалізує систему для роботи з дитячими подарунками з цукерок, демонструючи використання наслідування та поліморфізму в Java.

**Варіант:** C13 = 1 (Визначити ієрархію цукерок та інших солодощів)

## Функціональність

- **Ієрархія цукерок**: Абстрактний базовий клас `Candy` та три конкретні підкласи:

  - `ChocolateCandy` - шоколадні цукерки
  - `CaramelCandy` - карамельні цукерки
  - `JellyCandy` - желейні цукерки

- **Дитячий подарунок**: Клас `Gift` для збору та управління колекцією цукерок

  - Додавання цукерок з перевіркою переповнення
  - Розрахунок загальної ваги подарунка
  - Розрахунок загальної вартості подарунка
  - Сортування цукерок за різними параметрами
  - Пошук цукерок за діапазоном вмісту шоколаду

- **Обробка виключень**: Спеціалізовані виключення для різних сценаріїв помилок

## Структура проєкту

```
src/
├── model/
│   ├── Candy.java                    # Абстрактний базовий клас
│   ├── ChocolateCandy.java           # Шоколадні цукерки
│   ├── CaramelCandy.java             # Карамельні цукерки
│   └── JellyCandy.java               # Желейні цукерки
├── exceptions/
│   ├── InvalidParameterException.java # Некоректні параметри
│   ├── GiftOverflowException.java    # Переповнення подарунка
│   └── NotFoundException.java        # Об'єкт не знайдено
├── utils/
│   ├── Sorter.java                   # Компаратори для сортування
│   └── Finder.java                   # Утиліти для пошуку
├── Gift.java                         # Клас дитячого подарунка
└── Main.java                         # Головний клас з демонстрацією
```

## Компіляція та запуск

### Компіляція

```bash
javac -d build -sourcepath src/com/lab5/candygift (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
```

### Запуск

```bash
java -cp build Main
```

## Використання

### Приклад створення цукерок

```java
// Створити різні типи цукерок
ChocolateCandy chocolate = new ChocolateCandy("ChocoDeluxe", 15.0, 12.5, 85.0, "Ghana");
CaramelCandy caramel = new CaramelCandy("CaramelJoy", 10.0, 5.0, 5.0, true);
JellyCandy jelly = new JellyCandy("BerryJelly", 8.0, 3.2, 0.0, "berry");
```

### Приклад роботи з подарунком

```java
// Створити подарунок
Gift gift = new Gift(10);

// Додати цукерки
gift.addCandy(chocolate);
gift.addCandy(caramel);
gift.addCandy(jelly);

// Розрахувати загальну вагу та вартість
double weight = gift.totalWeightGrams();
double price = gift.totalPriceUAH();

// Відсортувати за вмістом шоколаду
gift.sort(Sorter.byChocolatePercentAsc());

// Знайти цукерку за діапазоном
try {
    Candy found = Finder.findFirstByChocolatePercentRange(
        gift.getCandies(), 40.0, 90.0
    );
    System.out.println("Знайдено: " + found);
} catch (NotFoundException e) {
    System.out.println("Не знайдено: " + e.getMessage());
}
```

## Особливості реалізації

### Наслідування

- `Candy` є абстрактним базовим класом з загальними властивостями:

  - Назва цукерки
  - Вага в грамах
  - Ціна в гривнях
  - Відсоток вмісту шоколаду (0-100%)

- Підкласи розширюють функціональність:
  - `ChocolateCandy`: додає інформацію про походження какао
  - `CaramelCandy`: додає інформацію про наявність начинки
  - `JellyCandy`: додає інформацію про смак

### Поліморфізм

- Використання поліморфізму в класі `Gift`, який працює з масивом типу `Candy[]`
- Перевизначення методу `toString()` в кожному підкласі
- Використання компараторів для сортування різних типів цукерок

### Обробка виключень

- **InvalidParameterException**: викидається при некоректних вхідних параметрах
- **GiftOverflowException**: викидається при спробі додати цукерку в заповнений подарунок
- **NotFoundException**: викидається при неуспішному пошуку
