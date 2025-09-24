package uz.salvadore.loancalculator.common;

import java.util.Arrays;

public enum PaymentType {

  ANNUITY(1),
  DEFERENTIAL(2);

  private final int type;

  PaymentType(final int type) {
    this.type = type;
  }

  PaymentType of(final int type) {
    return Arrays.stream(PaymentType.values()).filter(i -> i.getType() == type).findFirst().orElseThrow();
  }

  public int getType() {
    return type;
  }

}
