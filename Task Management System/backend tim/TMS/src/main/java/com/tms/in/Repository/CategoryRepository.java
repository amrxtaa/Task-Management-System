package com.tms.in.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tms.in.Entity.Category;


@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer>{

	boolean existsByCategoryId(int categoryId);
	//

	boolean existsById(int categoryId);

}
