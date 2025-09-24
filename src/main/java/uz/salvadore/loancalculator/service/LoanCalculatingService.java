package uz.salvadore.loancalculator.service;

import uz.salvadore.loancalculator.common.PaymentType;
import uz.salvadore.loancalculator.domain.LoanPayment;

import java.time.LocalDate;

public interface LoanCalculatingService {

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

}
