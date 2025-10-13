package model;

import java.io.Serializable;

/**
 * .頂き物の情報を保持するクラス
 */
public class GiftItem implements Serializable {
  private String giftID;
  private String what;
  private String when;
  private String who;
  private String why;
  private String howMuch;
  private String needReturn;
  private boolean hasGaveReturn = false;

  /**
   * .コンストラクタ
   */
  public GiftItem() {}

  public GiftItem(String giftID, String what, String when, String who, String why, String howMuch,
      String needReturn) {
    this.giftID = giftID;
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
  public String getGiftID() {
    return this.giftID;
  }

  public String getWhat() {
    return this.what;
  }

  public String getWhen() {
    return this.when;
  }

  public String getWho() {
    return this.who;
  }

  public String getWhy() {
    return this.why;
  }

  public String setHowMuch() {
    return this.howMuch;
  }

  public String getNeedReturn() {
    return this.needReturn;
  }

  public boolean gethasGaveReturn() {
    return this.hasGaveReturn;
  }


  /**
   * .setterメソッド
   */
  public void setGiftID(String giftID) {
    this.giftID = giftID;
  }

  public void setWhat(String what) {
    this.what = what;
  }

  public void setWhen(String when) {
    this.when = when;
  }

  public void setWho(String who) {
    this.who = who;
  }

  public void setWhy(String why) {
    this.why = why;
  }

  public void setHowMuch(String howMuch) {
    this.howMuch = howMuch;
  }

  public void setNeedReturn(String needReturn) {
    this.needReturn = needReturn;
  }

  public void sethasGaveReturn(boolean hasGaveReturn) {
    this.hasGaveReturn = hasGaveReturn;
  }

}
