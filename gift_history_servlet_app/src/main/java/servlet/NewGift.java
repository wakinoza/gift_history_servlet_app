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
import java.util.List;
import model.GiftItem;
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

    String what = request.getParameter("what");
    String mouth = request.getParameter("mouth");
    String day = request.getParameter("day");
    String who = request.getParameter("who");
    String why = request.getParameter("why");
    String howMuch = request.getParameter("howMuch");
    String needReturnString = request.getParameter("needReturn");
    boolean needReturn;
    if ("true".equals(needReturnString)) {
      needReturn = true;
    } else if ("false".equals(needReturnString)) {
      needReturn = false;
    }

    GiftItem gitfItem = new GiftItem(what, mouth + "月" + day, who, why, howMuch, needReturn);

    GiftItemLogic giftItemLogic = new GiftItemLogic();
    giftItemLogic.add(giftItem, giftItemList);

    application.setAttribute("giftItemList", giftItemList);
    RequestDispatcher dispatcher = request.getRequestDispatcher("Main");
    dispatcher.forward(request, response);
  }

}
