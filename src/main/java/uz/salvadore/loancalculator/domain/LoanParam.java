package uz.salvadore.loancalculator.domain;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LoanParam {

  LocalDate date;
  int daysCountInMonth;
  int monthNum;
  BigDecimal balanceAtStart;
  BigDecimal percent;
  BigDecimal mainDebt;
  BigDecimal total;
  BigDecimal balanceAtEnd;

}
