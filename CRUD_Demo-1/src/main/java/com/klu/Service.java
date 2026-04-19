package com.klu;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
@org.springframework.stereotype.Service

public class Service {
@Autowired
Repo r;

public String insertData(Product product) {
	r.save(product);
	return "Data saved success";
}

public List<Product> retrivedata(){
	return r.findAll();
}

public String updateData(Product product) {
	if(r.existsById(product.getId())) {
		r.save(product);
		return "Data updated succes";
	}else {
		return "Id not found";
	}
}

public String deleteData(int id) {
    if (r.existsById(id)) {
        r.deleteById(id);
        return "Data deleted successfully";
    } else {
        return "Product not found";
    }
  }
}
