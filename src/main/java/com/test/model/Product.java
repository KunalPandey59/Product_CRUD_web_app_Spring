package com.test.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class Product {

	private int pid;

	@NotBlank(message = "Product Name Required")
	private String pname;

	@Min(value = 1, message = "Qty must be greater than 0") // @Max(value=10,message="Qty must be less or equal to than
															// 10")
	private int qty;

	@DecimalMin(value = "0.01", message = "Price must be positive")
	private double price;

	@DateTimeFormat(pattern = "dd-MM-yyyy")
	private LocalDate mfgdate;

	private String imagefilename;

	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Product(int pid, @NotBlank(message = "Product Name Required") String pname,
			@Min(value = 1, message = "Qty must be greater than 0") int qty,
			@DecimalMin(value = "0.01", message = "Price must be positive") double price, LocalDate mfgdate,
			String imagefilename) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.qty = qty;
		this.price = price;
		this.mfgdate = mfgdate;
		this.imagefilename = imagefilename;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public LocalDate getMfgdate() {
		return mfgdate;
	}

	public void setMfgdate(LocalDate mfgdate) {
		this.mfgdate = mfgdate;
	}

	public String getImagefilename() {
		return imagefilename;
	}

	public void setImagefilename(String imagefilename) {
		this.imagefilename = imagefilename;
	}

	@Override
	public String toString() {
		return "Product [pid=" + pid + ", pname=" + pname + ", qty=" + qty + ", price=" + price + ", mfgdate=" + mfgdate
				+ ", imagefilename=" + imagefilename + "]";
	}

}
