package model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * .頂き物の情報を保持するクラス
 */
public class GiftItem implements Serializable {
  private String what;
  private LocalDate when;
  private String who;
  private String why;
  private int howMuch;
  private boolean needReturn;
  private boolean hasGaveReturn;
  private LocalDate whenHasGaveReturn;

  /**
   * .コンストラクタ
   */
  public GiftItem() {}

  public GiftItem(String what, LocalDate when, String who, String why, int howMuch,
      boolean needReturn) {
    this.what = what;
    this.when = when;
    this.who = who;
    this.why = why;
    this.howMuch = howMuch;
    this.needReturn = needReturn;
  }

  /**
   * .getterメソッド
   */
  public String getWhat() {
    return this.what;
  }

  public LocalDate getWhen() {
    return this.when;
  }

  public String getWho() {
    return this.who;
  }

  public String getWhy() {
    return this.why;
  }

  public int setHowMuch() {
    return this.howMuch;
  }

  public boolean getNeedReturn() {
    return this.needReturn;
  }

  public boolean gethasGaveReturn() {
    return this.hasGaveReturn;
  }

  public LocalDate getwhenHasGaveReturn() {
    return this.whenHasGaveReturn;
  }

  /**
   * .setterメソッド
   */
  public void setWhat(String what) {
    this.what = what;
  }

  public void setWhen(LocalDate when) {
    this.when = when;
  }

  public void setWho(String who) {
    this.who = who;
  }

  public void setWhy(String why) {
    this.why = why;
  }

  public void setHowMuch(int howMuch) {
    this.howMuch = howMuch;
  }

  public void setNeedReturn(boolean needReturn) {
    this.needReturn = needReturn;
  }

  public void sethasGaveReturn(boolean hasGaveReturn) {
    this.hasGaveReturn = hasGaveReturn;
  }

  public void setwhenHasGaveReturn(LocalDate whenHasGaveReturn) {
    this.whenHasGaveReturn = whenHasGaveReturn;
  }
}
