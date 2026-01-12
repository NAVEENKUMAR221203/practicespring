package com.example.demo.Controller;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.Model.prmodel;
import com.example.demo.Service.prservice;

@RestController
public class prController {

    @Autowired
    private prservice prserv;


    @PostMapping("/add")

    public ResponseEntity<String>addmethod(@RequestBody prmodel prm)
    {
        prserv.savemethod(prm);
        if(prm!=null)
        {
            return  new ResponseEntity<>("created success",HttpStatus.CREATED);
        }
        else
        {
            return ResponseEntity.badRequest().body("not created");
        }

    }

    @GetMapping("/get/{id}")
      
    public prmodel getmethod(@PathVariable int id)
    {
         return prserv.get(id);
    }
    
    @GetMapping("/getall")

    public ResponseEntity<List<prmodel>>getallmethod()
    {
        return ResponseEntity.ok(prserv.getallmethod());
    }
    

    @GetMapping("/getsorted/{field}")
    public ResponseEntity<List<prmodel>> getsorted(@PathVariable String field)
    {
        return ResponseEntity.ok(prserv.getsorted(field));
    }


    @GetMapping("/getlist/{name}/{dob}")
    public ResponseEntity<List<prmodel>> getlist(@PathVariable String name, @PathVariable String dob)
    {
        return ResponseEntity.ok(prserv.getList(name, dob));
    }
    @GetMapping("/paging")
    public Page<prmodel> getPaging(@RequestParam int pageno, @RequestParam int size)
    {
        return prserv.getPaging(pageno, size);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<prmodel> updatemethod(@PathVariable int id,@RequestBody prmodel prm)
    {
        if(prserv.update(id,prm)==true)
        {
            return ResponseEntity.ok(prserv.get(id));
        }
        else
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<prmodel> deletemethod(@PathVariable int id)
    {
        if(prserv.deletemethod(id)==true)
        {
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
