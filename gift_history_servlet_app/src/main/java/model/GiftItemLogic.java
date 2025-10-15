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

  public GiftItem getGiftItem(String id, List<GiftItem> giftItemList) {
    for (GiftItem giftItem : giftItemList) {
      if (giftItem.getId().equals(id)) {
        return giftItem;
      }
    }
    throw new java.util.NoSuchElementException("指定されたID (" + id + ") のGiftItemが見つかりません。");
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
