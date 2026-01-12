package com.example.demo.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.demo.Model.prmodel;

@Repository
public interface prrepo  extends JpaRepository<prmodel,Integer>
{
    // @Query("SELECT p FROM prmodel p WHERE p.name = :field")
    // List<prmodel> findsort(@Param("field") String field);
     List<prmodel> findByName(String name);


     @Query("select p from prmodel p where p.name=?1 and p.dob=?2")
     List<prmodel> findList(String name,String dob);
}

     
