package com.example.demo.Service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.autoconfigure.web.DataWebProperties.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.demo.Model.prmodel;
import com.example.demo.Repository.prrepo;

@Service
public class prservice {

       @Autowired
       private prrepo prrep;

      public  void savemethod(prmodel prm)
      {
            prrep.save(prm);
      }
      public prmodel get(int id)
      {
           return prrep.findById(id).orElse(null);
      }
      public List<prmodel> getallmethod()
      {
         return prrep.findAll();
      }
      public List<prmodel> getsorted(String field) {
        return prrep.findByName(field);
      }

      public List<prmodel>getList(String name,String dob)
      {
              return prrep.findList(name,dob);
      }

      public boolean update(int id,prmodel prm)
      {
            if(this.get(id)==null)
            {
                  return false;
            }
            try{
                  // prm.setId(id);
                  prrep.save(prm);
            }
            catch(Exception e)
            {
                  return false;
            }
            return true;
      }
      public boolean deletemethod(int id)
      {
            if(this.get(id)==null)
            {
                  return false;
            }
            try{
                  prrep.deleteById(id);
            }
            catch(Exception e)
            {
                  return false;
            }
            return true;
      }
      public Page<prmodel> getPaging(int pageno, int size) {
            PageRequest pageable=PageRequest.of(pageno, size);
            return prrep.findAll(pageable);

      }

      

    
}
