package com.controller;

/*药品管理控制层
 * 1.显示所有药品信息
 * 2.编辑药品信息
 * 3.删除药品信息
 * 4.添加药品信息
 * 5.更新药品信息
 * 6.搜索药品信息
 */

import com.entity.Drug;
import com.service.DrugService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/drugManagementServlet")
public class DrugManagementServlet extends HttpServlet {
    private DrugService drugService = new DrugService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null) {
            // 默认显示所有药品
            List<Drug> drugs = drugService.findAll();
            request.setAttribute("drugs", drugs);
            request.getRequestDispatcher("pharmacist_drugManagement.jsp").forward(request, response);
            return;
        }

        switch (action) {
            case "search":
                String name = request.getParameter("name");
                List<Drug> drugsSearch = drugService.findAll();
                if (name != null && !name.trim().isEmpty()) {
                    final String searchName = name.toLowerCase();
                    drugsSearch.removeIf(drug -> !drug.getName().toLowerCase().contains(searchName));
                }
                request.setAttribute("drugs", drugsSearch);
                request.getRequestDispatcher("pharmacist_drugManagement.jsp").forward(request, response);
                break;
            case "edit":
                int id = Integer.parseInt(request.getParameter("id"));
                Drug drug = drugService.findById(id);
                request.setAttribute("drug", drug);
                request.setAttribute("drugs", drugService.findAll());
                request.getRequestDispatcher("pharmacist_drugManagement.jsp").forward(request, response);
                break;
            case "delete":
                int deleteId = Integer.parseInt(request.getParameter("id"));
                boolean success = drugService.delete(deleteId);
                request.setAttribute("drugs", drugService.findAll());
                request.setAttribute("message", success ? "删除成功" : "删除失败");
                request.getRequestDispatcher("pharmacist_drugManagement.jsp").forward(request, response);
                break;
            case "add":
                request.setAttribute("drugs", drugService.findAll());
                request.getRequestDispatcher("pharmacist_drugManagement.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        if (action.equals("add")) {
            // 添加药品
            String name = request.getParameter("name");
            int stock = Integer.parseInt(request.getParameter("stock"));
            double price = Double.parseDouble(request.getParameter("price"));
            System.out.println("name:" + name);
            System.out.println("stock:" + stock);
            System.out.println("price:" + price);
            Drug drug = new Drug(name, stock, price);
            boolean success = drugService.add(drug);
            request.setAttribute("message", success ? "添加成功" : "添加失败");
            request.setAttribute("drugs", drugService.findAll());
            request.getRequestDispatcher("pharmacist_drugManagement.jsp").forward(request, response);
        }
        else if (action.equals("update")) {
            // 更新药品信息
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            int stock = Integer.parseInt(request.getParameter("stock"));
            double price = Double.parseDouble(request.getParameter("price"));

            Drug drug = new Drug(name, stock, price);
            drug.setId(id);
            boolean success = drugService.update(drug);
            request.setAttribute("message", success ? "更新成功" : "更新失败");
            request.setAttribute("drugs", drugService.findAll());
            request.getRequestDispatcher("pharmacist_drugManagement.jsp").forward(request, response);
        }
    }
}