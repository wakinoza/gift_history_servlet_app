package model;

import java.util.List;

public class GiftItemLogic {

  /**
   * . GiftItemインスタンスをgiftoItemListに追加するメソッド
   *
   * @param giftoItem GiftItemインスタンス
   * @param giftItemList GiftItemのList
   */
  public void add(GiftItem giftItem, List<GiftItem> giftItemList) {
    giftItemList.add(0, giftItem);
  }

}
