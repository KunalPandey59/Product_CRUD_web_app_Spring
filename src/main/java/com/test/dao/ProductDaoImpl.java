
package com.test.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test.model.Product;

import jakarta.validation.Valid;

@Repository
public class ProductDaoImpl implements ProductDao {

    @Autowired
    private JdbcTemplate jdbctemplate;

    // 1. Display All Products
    @Override
    public List<Product> getAllProduct() {

        String sql = "select * from product";

        List<Product> plist = jdbctemplate.query(sql, (rs, rownumber) -> {

            Product p = new Product();

            p.setPid(rs.getInt("pid"));
            p.setPname(rs.getString("pname"));
            p.setQty(rs.getInt("qty"));
            p.setPrice(rs.getDouble("price"));
            p.setMfgdate(rs.getDate("mfgdate").toLocalDate());
            p.setImagefilename(rs.getString("imagefilename"));

            return p;
        });

        return plist;
    }

    // 2. Delete Product By ID
    @Override
    public boolean deleteProduct(int pid) {

        String sql = "DELETE FROM product WHERE pid = ?";

        int n = jdbctemplate.update(sql, pid);

        return n > 0;
    }

    // 3. Add New Product
    @Override
    public boolean addNewProduct(@Valid Product p) {

        String sql = "INSERT INTO product VALUES(?,?,?,?,?,?)";

        int n = jdbctemplate.update(sql, new Object[] {
                p.getMfgdate(),
                p.getPid(),
                p.getPrice(),
                p.getQty(),
                p.getPname(),
                p.getImagefilename()
        });

        return n > 0;
    }

    // 4. Display Product By ID
    @Override
    public Product getProductById(int pid) {

        String sql = "SELECT * FROM product WHERE pid = ?";

        Product prod = jdbctemplate.queryForObject(
                sql,
                new Object[] { pid },
                new BeanPropertyRowMapper<>(Product.class)
        );

        return prod;
    }

    // 5. Update Product
    @Override
    public boolean updateProduct(@Valid Product product) {

        String sql = "UPDATE product SET qty = ?, price = ? WHERE pid = ?";

        int n = jdbctemplate.update(sql, new Object[] {
                product.getQty(),
                product.getPrice(),
                product.getPid()
        });

        return n > 0;
    }
}
