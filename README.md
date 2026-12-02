# Практична 4. Багатопотокова система замовлень

Java 21, Maven. Відкрийте pom.xml в IntelliJ IDEA, оберіть JDK 21, дочекайтеся імпорту Maven. Запустіть shop.threads.Main (модуль order-threads).

Три JPMS-модулі: processing — моделі та generics; storage — synchronized список; threads — пул потоків, Faker, лямбди та method references. Увімкніть annotation processing для Lombok, якщо IDE цього не зробить автоматично.

Перевірка: `mvn test` у папці проєкту. Для №4 потрібен інтернет для залежностей.
