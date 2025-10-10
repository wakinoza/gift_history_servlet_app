package model;

import java.util.List;

public class GiftItemLogic {

  /**
   * . TodoItemインスタンスをtodoItemListに追加するメソッド
   *
   * @param todoItem TodoItemインスタンス
   * @param todoItemList TodoItemのList
   */
  public void add(GiftItem giftItem, List<GiftItem> giftItemList) {
    giftItemList.add(0, giftItem);
  }

}
