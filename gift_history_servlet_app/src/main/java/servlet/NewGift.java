package servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import model.GiftItem;
import model.GiftItemLogic;

/**
 * Servlet implementation class NewGift
 */
@WebServlet("/NewGift")
public class NewGift extends HttpServlet {
  private static final long serialVersionUID = 1L;

  /**
   * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
   */
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {

    request.getRequestDispatcher("WEB-INF/jsp/newGift.jsp").forward(request, response);
  }

  /**
   * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
   */
  @SuppressWarnings("unchecked")
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {

    ServletContext application = this.getServletContext();
    List<GiftItem> giftItemList = (List<GiftItem>) application.getAttribute("giftItemList");

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
    LocalDateTime now = LocalDateTime.now();
    String id = formatter.format(now);

    String what = request.getParameter("what");
    String when = request.getParameter("when");
    String who = request.getParameter("who");
    String why = request.getParameter("why");
    String howMuch = request.getParameter("howMuch");
    String needReturn = request.getParameter("needReturn");

    GiftItem gitfItem = new GiftItem(id, what, when, who, why, howMuch, needReturn);

    GiftItemLogic giftItemLogic = new GiftItemLogic();
    giftItemLogic.add(gitfItem, giftItemList);

    application.setAttribute("giftItemList", giftItemList);
    request.getRequestDispatcher("Main").forward(request, response);
  }

}
