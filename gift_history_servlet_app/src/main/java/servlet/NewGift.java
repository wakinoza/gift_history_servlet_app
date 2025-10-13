package servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import model.GiftItem;
import model.GiftItemLogic;
import model.User;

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

    HttpSession session = request.getSession();
    User loginUser = (User) session.getAttribute("loginUser");

    if (loginUser == null) {
      response.sendRedirect("index.jsp");

    } else {
      RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/newGift.jsp");
      dispatcher.forward(request, response);
    }
  }

  /**
   * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
   */
  @SuppressWarnings("unchecked")
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {

    request.setCharacterEncoding("UTF-8");
    ServletContext application = this.getServletContext();
    List<GiftItem> giftItemList = (List<GiftItem>) application.getAttribute("giftItemList");
    
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
    LocalDateTime now = LocalDateTime.now();
    String giftID = formatter.format(now);

    String what = request.getParameter("what");
    String when = request.getParameter("when");
    String who = request.getParameter("who");
    String why = request.getParameter("why");
    String howMuch = request.getParameter("howMuch");
    String needReturn = request.getParameter("needReturn");

    if (what == null || when.length() == 0) {
      what = "未回答";
    }
    if (when == null || when.length() == 0) {
      when = "未回答";
    }
    if (who == null || who.length() == 0) {
      who = "未回答";
    }
    if (why == null || why.length() == 0) {
      why = "未回答";
    }
    if (howMuch == null || howMuch.length() == 0) {
      howMuch = "未回答";
    }
    if (needReturn == null) {
      needReturn = "未回答";
    }

    GiftItem gitfItem = new GiftItem(giftID、what, when, who, why, howMuch, needReturn);

    GiftItemLogic giftItemLogic = new GiftItemLogic();
    giftItemLogic.add(gitfItem, giftItemList);

    application.setAttribute("giftItemList", giftItemList);
    RequestDispatcher dispatcher = request.getRequestDispatcher("Main");
    dispatcher.forward(request, response);
  }

}
