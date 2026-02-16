package com.codegnan.web;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import com.codegnan.dto.Car;
import com.codegnan.service.CarService;
import com.codegnan.service.CarServiceImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("*.do")
public class CarControllerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	CarService service = new CarServiceImpl();
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String uri = request.getRequestURI();
		response.setContentType("text/html");
		// Handle lsit.do from menu.
		if (uri.endsWith("list.do")) {
			try (PrintWriter out = response.getWriter()) {
				List<Car> cars = service.getAllCar();
				if (cars == null || cars.isEmpty()) {
					out.println("<h3 style='color:red align='center'>No Cars Found</h3>");
				} else {
					out.println("<html><body bgcolor='DDF7F3'><center><br><br>");
					out.println("<h2 style='color:green'>Car List</h2>");
					out.println("<table border='1' cellpadding='10'");
					out.println("<tr style='background-color:lightgray'>"
							+ "<th>Id</th><th>Brand><th>Model</th><th>Price</th></tr>");
					for (Car emp : cars) {
						out.println("<tr>");
						out.println("<td>" + emp.getId() + "</td>");
						out.println("<td>" + emp.getBrand() + "</td>");
						out.println("<td>" + emp.getModel() + "</td>");
						out.println("<td>" + emp.getPrice() + "</td>");
						out.println("<td>" + "<a href='edit.do?id=" + emp.getId() + "'>Edit</a> | "
								+ "<form action='delete.do' method='post' style='display:inline;'>"
								+ "<input type='hidden' name='id' value='" + emp.getId() + "'>"
								+ "<input type='submit' value='Delete' "
								+ "onclick=\"return confirm('Are you sure?')\">" + "</form></td>");
						out.println("</tr>");
					}
					out.println("</table></center></body></html>");
				}
			}
		} else {
			if (uri.endsWith("edit.do")) {
				int id = Integer.parseInt(request.getParameter("id"));
				Car car = service.getCarById(id);
				try (PrintWriter out = response.getWriter()) {
					if (car == null) {
						forward("/notExisted.html", request, response);
					} else {
						printEditForm(out, car);
					}
				}
			}
		}
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		String uri = request.getRequestURI();
		try (PrintWriter out = response.getWriter()) {
			if (uri.endsWith("add.do")) {
				int id = Integer.parseInt(request.getParameter("id"));
				String brand = request.getParameter("brand");
				String model = request.getParameter("model");
				double price = Double.parseDouble(request.getParameter("price"));
				Car car = new Car(id, brand, model, price);
				String status = service.addCar(car);
				redirectToPage(status, request, response);
			} else {
				if (uri.endsWith("search.do")) {
					int id = Integer.parseInt(request.getParameter("id"));
					Car car = service.getCarById(id);
					if (car == null) {
						forward("/notexisted.html", request, response);
					} else {
						out.println("<html><body bgcolor='DDF7E3'><center><br><br><table border='1'>");
						out.println("<tr><td>Car Id</td><td>" + car.getId() + "</td></tr>");
						out.println("<tr><td>Car Brand</td><td>" + car.getBrand() + "</td></tr>");
						out.println("<tr><td>Car Model</td><td>" + car.getModel() + "</td></tr>");
						out.println("<tr><td>Car Price</td><td>" + car.getPrice() + "</td></tr>");
						out.println("</table></center></body></html>");
					}
				} else {
					if (uri.endsWith("delete.do")) {
						int id = Integer.parseInt(request.getParameter("id"));
						String status = service.deleteCar(id);
						redirectToPage(status, request, response);
					} else {
						if (uri.endsWith("update.do")) {
							int id = Integer.parseInt(request.getParameter("id"));
							String brand = request.getParameter("brand");
							String model = request.getParameter("model");
							double price = Double.parseDouble(request.getParameter("price"));
							Car car = new Car(id, brand, model, price);
							String status = service.updateCar(car);
							redirectToPage(status, request, response);
						} else {
							if (uri.endsWith("edit.do")) {
								int id = Integer.parseInt(request.getParameter("id"));
								Car car = service.getCarById(id);
								if (car == null) {
									forward("notexisted.html", request, response);
								} else {
									printEditForm(out, car);
								}
							}
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			try (PrintWriter out = response.getWriter()) {
				out.println("<h3 style='color:red'>Error Occured : " + e.getMessage() + "</h3>");
			}
		}
	}
	private void printEditForm(PrintWriter out, Car car) {
		out.println("<html><body bgcolor='FAF1E4'><center>");
		out.println("<h2 style='color:blue'>EditCar</h2>");
		out.println("<form action='update.do' method='post'>");
		out.println("<table>");
		out.println("<tr><td>Car Id:</td><td><input type='text' name='id' value='"
		+ car.getId()+ "' readonly></td></tr>");
		out.println("<tr><td>Brand:</td><td><input type='text' name='brand' value='"
				+ car.getBrand() + "'></td></tr>");
		out.println("<tr><td>Model:</td><td><input type='text' name='model' value='"
				+ car.getModel() + "'></td></tr>");
		out.println(
				"<tr><td>Price:</td><td><input type='text' name='price' value='"
		+ car.getPrice() + "'></td></tr>");
		out.println("<tr><td colspan='2' align='center'><input type='submit' "
		+ "value='Update'></td></tr>");
		out.println("</table></form></center></body></html>");
	}
	private void redirectToPage(String status, HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		switch (status.toLowerCase()) {
		case "success" -> forward("/success.html", request, response);
		case "failure" -> forward("/failure.html", request, response);
		case "existed" -> forward("/existed.html", request, response);
		default -> forward("error.html", request, response);
		}
	}
	private void forward(String page, HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher rd = request.getRequestDispatcher(page);
		rd.forward(request, response);
	}
}
