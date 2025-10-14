package servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import model.GiftItem;
import model.GiftItemLogic;

/**
 * Servlet implementation class ViewGiftDetail
 */
@WebServlet("/ViewGiftDetail")
public class ViewGiftDetail extends HttpServlet {
  private static final long serialVersionUID = 1L;

  /**
   * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
   */
  @SuppressWarnings("unchecked")
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    ServletContext application = this.getServletContext();
    List<GiftItem> giftItemList = (List<GiftItem>) application.getAttribute("giftItemList");

    String id = request.getParameter("id");

    GiftItemLogic giftItemLogic = new GiftItemLogic();
    GiftItem currentGiftItem = giftItemLogic.getGiftItem(id, giftItemList);

    application.setAttribute("currentGiftItem", currentGiftItem);
    request.getRequestDispatcher("WEB-INF/jsp/viewGiftDetail.jsp").forward(request, response);


  }

}
