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
    if (giftItemList != null) {
      giftItemList.add(0, giftItem);
    } else {
      giftItemList.add(giftItem);
      // TODO 対応方法を調べる
    }
  }

  public GiftItem getGiftItem(String id, List<GiftItem> giftItemList) {
    for (GiftItem giftItem : giftItemList) {
      if (giftItem.getId().equals(id)) {
        return giftItem;
      } else {
        // TODO 例外をスローする
      }
    }
  }

  public void returned(String id, List<GiftItem> giftItemList) {
    GiftItem currentGiftItem = getGiftItem(id, giftItemList);
    currentGiftItem.sethasGaveReturn("返礼済み");
  }

  public void remove(String id, List<GiftItem> giftItemList) {
    GiftItem currentGiftItem = getGiftItem(id, giftItemList);
    giftItemList.remove(giftItemList.indexOf(currentGiftItem));
  }
}
