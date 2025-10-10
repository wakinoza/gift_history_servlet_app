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
    if (giftItemList == null) {
      giftItemList.add(giftItem);
    } else {
      giftItemList.add(0, giftItem);
    }
  }
}
