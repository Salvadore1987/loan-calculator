package uz.salvadore.loancalculator.service;

import uz.salvadore.loancalculator.common.PaymentType;
import uz.salvadore.loancalculator.domain.LoanParam;
import uz.salvadore.loancalculator.domain.LoanPayment;
import uz.salvadore.loancalculator.utils.ExcelFunction;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class LoanCalculatingServiceImpl implements LoanCalculatingService {


  @Override
  public double loanAmountPercent(LocalDate loanDate, double loanRate, int loanSum, int loanTerm, PaymentType paymentType) {
    return loanPaymentCalculate(loanDate, loanRate, loanSum, loanTerm, paymentType).getTotalPercent().doubleValue();
  }

  @Override
  public double fullLoanAmount(double loanAmountPercent, double loanRate, int insurancePayment, int otherService, int loanCommission) {
    final int otherExpenses = insurancePayment + otherService + loanCommission;
    double fullLoanAmount = ((loanAmountPercent + otherExpenses) * loanRate) / loanAmountPercent;
    return BigDecimal.valueOf(fullLoanAmount).setScale(1, RoundingMode.HALF_UP).doubleValue();
  }

  @Override
  public LoanPayment loanSchedule(LocalDate loanDate, double loanRate, int loanSum, int loanTerm, PaymentType paymentType) {
    return loanPaymentCalculate(loanDate, loanRate, loanSum, loanTerm, paymentType);
  }

  private LoanPayment loanPaymentCalculate(LocalDate loanDate,
                                           double loanRate,
                                           int loanSum,
                                           int loanTerm,
                                           PaymentType paymentType) {
    BigDecimal totalPercent = BigDecimal.ZERO;
    BigDecimal totalLoan = BigDecimal.ZERO;
    BigDecimal totalPayment = BigDecimal.ZERO;
    BigDecimal payment = BigDecimal.ZERO;
    int preTermTemp = 0;
    if (paymentType == PaymentType.ANNUITY) {
      payment = BigDecimal.valueOf(ExcelFunction.pmt(loanRate / 12.0D / 100.0D, loanTerm, loanSum)).negate();
    } else if (paymentType == PaymentType.DEFERENTIAL) {
      payment = (new BigDecimal(loanSum)).divide(new BigDecimal(loanTerm - preTermTemp), 0, RoundingMode.CEILING);
    }

    List<LoanParam> loanPaymentReturn = new ArrayList<>();

    LocalDate curMonth = loanDate;

    for (int i = 0; i < loanTerm; i++) {
      if (i != 0) {
        curMonth = curMonth.plusMonths(1);
      }

      LocalDate nextMonth = curMonth.plusMonths(1);

      int daysBetween = (int) ChronoUnit.DAYS.between(curMonth, nextMonth);

      BigDecimal startMonthBalance = i > 0 ? loanPaymentReturn.get(i - 1).getBalanceAtEnd() : new BigDecimal(loanSum);
      BigDecimal monthPercent;
      if (paymentType == PaymentType.DEFERENTIAL) {
        monthPercent = startMonthBalance.multiply(BigDecimal.valueOf(loanRate / 100.0D)).divide(BigDecimal.valueOf(365.0D), 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(daysBetween));
      } else {
        monthPercent = BigDecimal.valueOf(ExcelFunction.ipmt(loanRate / 12.0D / 100.0D, i + 1, loanTerm, loanSum)).negate();
      }

      BigDecimal monthMainDebt = BigDecimal.ZERO;
      if (paymentType == PaymentType.ANNUITY) {
        monthMainDebt = payment.subtract(monthPercent).compareTo(startMonthBalance) > 0 ? startMonthBalance : payment.subtract(monthPercent);
      } else if (paymentType == PaymentType.DEFERENTIAL) {
        monthMainDebt = payment;
      }

      BigDecimal monthPayTotal = monthPercent.add(monthMainDebt);
      BigDecimal endMonthBalance = startMonthBalance.subtract(monthMainDebt);
      if (i + 1 == loanTerm) {
        monthMainDebt = startMonthBalance;
        monthPayTotal = startMonthBalance.add(monthPercent);
        endMonthBalance = startMonthBalance.subtract(startMonthBalance);
      }

      LoanParam loanPaymentMonth = LoanParam.builder()
        .date(nextMonth)
        .daysCountInMonth(daysBetween)
        .monthNum(i + 1)
        .balanceAtStart(startMonthBalance.setScale(2, RoundingMode.valueOf(4)))
        .percent(monthPercent.setScale(2, RoundingMode.valueOf(4)))
        .mainDebt(monthMainDebt.setScale(2, RoundingMode.valueOf(4)))
        .total(monthPayTotal.setScale(2, RoundingMode.valueOf(4)))
        .balanceAtEnd(endMonthBalance.setScale(2, RoundingMode.valueOf(4)))
        .build();
      totalPercent = totalPercent.add(monthPercent);
      totalLoan = totalLoan.add(monthMainDebt);
      totalPayment = totalPayment.add(monthPayTotal);
      loanPaymentReturn.add(loanPaymentMonth);
    }
    return LoanPayment.builder()
      .loanPaymentTable(loanPaymentReturn)
      .totalPercent(totalPercent.setScale(2, RoundingMode.valueOf(4)))
      .totalLoan(totalLoan.setScale(2, RoundingMode.valueOf(4)))
      .totalPayment(totalPayment.setScale(2, RoundingMode.valueOf(4)))
      .loanType(paymentType.getType())
      .build();
  }

}
