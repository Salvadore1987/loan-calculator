# 💳 Loan Calculator Library

Библиотека позволяющая расчитывать графиг погашений по кредитам. 
Может учитывать как аннуитетные так и дифферианциальные типы выплат

## 🚀 Особенности

- **Расчет сумы погашения**: Возможность расчета суммы погашения по сумме кредита
- **Генерация графика погашения**: Возможность генерации графика погашения по выбраному периоду

### Подключение библиотеки

#### Для подключения библиотеки необходимо сбилдить проект и добавить библиотеку в зависимости Вашего проекта
```xml
    <dependency>
        <groupId>uz.salvadore</groupId>
        <artifactId>loan-calculator</artifactId>
        <version>1.0.0</version>
    </dependency>
```

### Использование

Для работы с библиотекой используется интерфейс `LoanCalculatingService`

### Типы погашений
Библиотека учитывает 2 вида погашений:
- Аннуитетный
- Дифферинцированный

Для этого в библиотеке используется тип `PaymentType`

```java
ANNUITY(1),
DEFERENTIAL(2);
```

### Методы интерфейса

#### 1. Расчет % по кредиту
```java
/**
 * This method calculate and return percent of loan amount
 *
 * @param loanDate    date of loan contract
 * @param loanRate    loan rate (26, 30, etc.)
 * @param loanSum     requested amount
 * @param loanTerm    loan term in month
 * @param paymentType payment type (ANNUITY, DEFERENTIAL)
 * @return value of calculating amount
 */
double loanAmountPercent(LocalDate loanDate,
                         double loanRate,
                         int loanSum,
                         int loanTerm,
                         PaymentType paymentType);
```

#### 2. Расчет ПСК
```java
/**
   * This method calculate and return percent of Full Loan Amount (PSK)
   *
   * @param loanAmountPercent percent of loan
   * @param loanRate          loan rate (26, 30, etc.)
   * @param insurancePayment  Страховой платеж
   * @param otherService      Другие услуги
   * @param loanCommission    Комиссия за организацию кредита
   * @return PSK
   */
  double fullLoanAmount(double loanAmountPercent,
                        double loanRate,
                        int insurancePayment,
                        int otherService,
                        int loanCommission);
```
#### 3. Генерация списка погашений
```java
/**
   * This method return schedule of loan
   *
   * @param loanDate    date of loan contract
   * @param loanRate    loan rate (26, 30, etc.)
   * @param loanSum     requested amount
   * @param loanTerm    loan term in month
   * @param paymentType payment type (ANNUITY, DEFERENTIAL)
   * @return loan schedule
   */
  LoanPayment loanSchedule(LocalDate loanDate,
                           double loanRate,
                           int loanSum,
                           int loanTerm,
                           PaymentType paymentType);
```
