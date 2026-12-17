package com.test.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.test.model.Product;
import com.test.model.User;
import com.test.service.ProductService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/product")
public class ProductController {

	static final String UPLOAD_FOLDER = "D:/Advance Java/Spring Framework/Product_CRUD_web_app_Spring/src/main/webapp/images/";

	@Autowired
	private ProductService pservice;

	@GetMapping("/viewproduct")
	public ModelAndView getAllProducts(HttpSession session) {
		User u = (User) session.getAttribute("user");

		if (u != null) {
			List<Product> plist = pservice.getAllProduct();
			return new ModelAndView("displayproduct", "plist", plist);
		} else {
			return new ModelAndView("loginform", "message", "Wrong credentials pls reenter");
		}

	}

	@GetMapping("/addproduct")
	public String addProduct(Model model) {
		model.addAttribute("product", new Product());

		return "addproduct";
	}

	@PostMapping("/save")
	public String insertProduct(@Valid @ModelAttribute("product") Product product, BindingResult result,
			@RequestParam("image") MultipartFile file) throws IllegalStateException, IOException {

		if (result.hasErrors()) {
			return "addproduct"; // jsp page
		} else {
			String fileName = file.getOriginalFilename();
			String path = UPLOAD_FOLDER;

			file.transferTo(new java.io.File(path + product.getPid() + fileName));

			product.setImagefilename(product.getPid() + fileName);

			boolean status = pservice.insertProduct(product);
			return "redirect:/product/viewproduct";
		}

	}

	@GetMapping("/editproduct/{pid}")
	public ModelAndView editProduct(@PathVariable("pid") int pid) {
		
		Product p = pservice.getById(pid);
		
		return new ModelAndView("editproduct", "p", p);

	}
	
	@PostMapping("/update")
	public String updateProduct(@Valid @ModelAttribute("p") Product product, BindingResult result,
			@RequestParam("image") MultipartFile file) throws IllegalStateException, IOException {

		if (result.hasErrors()) {
			return "addproduct"; // jsp page
		} else {
			String fileName = file.getOriginalFilename();
			String path = UPLOAD_FOLDER;

			file.transferTo(new java.io.File(path + product.getPid() + fileName));

			product.setImagefilename(product.getPid() + fileName);

			boolean status = pservice.updateProduct(product);
			return "redirect:/product/viewproduct";
		}

	}

	@GetMapping("/deleteproduct/{pid}")
	public String deleteProduct(@PathVariable("pid") int pid) {
		pservice.removeProduct(pid);

		return "redirect:/product/viewproduct";

	}

}
