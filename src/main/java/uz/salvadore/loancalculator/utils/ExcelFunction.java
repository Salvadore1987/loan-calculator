package uz.salvadore.loancalculator.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ExcelFunction {

  public static double pmt(double r, int nper, double pv, double fv, int type) {
    double pmt = -r * (pv * Math.pow(1.0D + r, (double)nper) + fv) / ((1.0D + r * (double)type) * (Math.pow(1.0D + r, (double)nper) - 1.0D));
    return pmt;
  }

  public static double pmt(double r, int nper, double pv, double fv) {
    return pmt(r, nper, pv, fv, 0);
  }

  public static double pmt(double r, int nper, double pv) {
    return pmt(r, nper, pv, 0.0D);
  }

  public static BigDecimal pmt(BigDecimal intRate, int nper, BigDecimal pv, BigDecimal fv, int type) {
    BigDecimal numerator = intRate.multiply(pv.multiply(BigDecimal.ONE.add(intRate).pow(nper)).add(fv));
    BigDecimal denominator = BigDecimal.ONE.add(intRate.multiply(BigDecimal.valueOf((long)type))).multiply(BigDecimal.ONE.add(intRate).pow(nper).subtract(BigDecimal.ONE));
    return numerator.divide(denominator, 4, RoundingMode.CEILING).negate();
  }

  public static BigDecimal pmt(BigDecimal intRate, int nper, BigDecimal pv, BigDecimal fv) {
    return pmt(intRate, nper, pv, fv, 0);
  }

  public static BigDecimal pmt(BigDecimal intRate, int nper, BigDecimal pv) {
    return pmt(intRate, nper, pv, BigDecimal.ZERO, 0);
  }

  public static double ipmt(double r, int per, int nper, double pv, double fv, int type) {
    double ipmt = fv(r, per - 1, pmt(r, nper, pv, fv, type), pv, type) * r;
    if (type == 1) {
      ipmt /= 1.0D + r;
    }

    return ipmt;
  }

  public static double ipmt(double r, int per, int nper, double pv, double fv) {
    return ipmt(r, per, nper, pv, fv, 0);
  }

  public static double ipmt(double r, int per, int nper, double pv) {
    return ipmt(r, per, nper, pv, 0.0D);
  }

  public static BigDecimal ipmt(BigDecimal intRate, int per, int nper, BigDecimal pv, BigDecimal fv, int type) {
    BigDecimal ipmt = fv(intRate, per - 1, pmt(intRate, nper, pv, fv, type), pv, type).multiply(intRate);
    if (type == 1) {
      ipmt = ipmt.divide(BigDecimal.ONE.add(intRate), 4, RoundingMode.CEILING);
    }

    return ipmt;
  }

  public static BigDecimal ipmt(BigDecimal intRate, int per, int nper, BigDecimal pv, BigDecimal fv) {
    return ipmt(intRate, per, nper, pv, fv, 0);
  }

  public static BigDecimal ipmt(BigDecimal intRate, int per, int nper, BigDecimal pv) {
    return ipmt(intRate, per, nper, pv, BigDecimal.ZERO);
  }

  public static double ppmt(double r, int per, int nper, double pv, double fv, int type) {
    return pmt(r, nper, pv, fv, type) - ipmt(r, per, nper, pv, fv, type);
  }

  public static double ppmt(double r, int per, int nper, double pv, double fv) {
    return pmt(r, nper, pv, fv) - ipmt(r, per, nper, pv, fv);
  }

  public static double ppmt(double r, int per, int nper, double pv) {
    return pmt(r, nper, pv) - ipmt(r, per, nper, pv);
  }

  public static double fv(double r, int nper, double pmt, double pv, int type) {
    double fv = -(pv * Math.pow(1.0D + r, (double)nper) + pmt * (1.0D + r * (double)type) * (Math.pow(1.0D + r, (double)nper) - 1.0D) / r);
    return fv;
  }

  public static double fv(double r, int nper, double c, double pv) {
    return fv(r, nper, c, pv, 0);
  }

  public static BigDecimal fv(BigDecimal intRate, int nper, BigDecimal pmt, BigDecimal pv, int type) {
    BigDecimal fvPositive = pv.multiply(BigDecimal.ONE.add(intRate).pow(nper)).add(pmt.multiply(BigDecimal.ONE.add(intRate.multiply(BigDecimal.valueOf((long)type)))).multiply(BigDecimal.ONE.add(intRate).pow(nper).subtract(BigDecimal.ONE)).divide(intRate, 4, RoundingMode.CEILING));
    return fvPositive.negate();
  }

  public static BigDecimal fv(BigDecimal intRate, int nper, BigDecimal pmt, BigDecimal pv) {
    return fv(intRate, nper, pmt, pv, 0);
  }

}
