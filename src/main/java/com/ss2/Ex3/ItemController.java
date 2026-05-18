package com.ss2.Ex3;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {
    public List<Item> items=new ArrayList<>();

    public ItemController() {
        items.add(new Item(1L, "Sữa", 100, 1000.0));
        items.add(new Item(2L, "Bánh", 200, 500.0));
    }

    //Get Item by Id
    @GetMapping(value = "/{id}", produces = {"application/json", "application/xml"})
    public ResponseEntity<Item> getItemById(@PathVariable Long id){
        return items.stream()
                .filter(i->i.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    //Post Create Item
    @PostMapping(consumes = {"application/json", "application/xml"}, produces = {"application/json", "application/xml"})
    public ResponseEntity<Item> createItem(@RequestBody Item item){
        items.add(item);
        return new ResponseEntity<>(item, HttpStatus.CREATED);
    }

    //Put Update Item
    @PutMapping(value = "/{id}", consumes = {"application/json", "application/xml"})
    public ResponseEntity<Item> updateItem(@PathVariable Long id, @RequestBody Item item){
        for(int i=0;i<items.size();i++){
            if(items.get(i).getId().equals(id)){
                item.setId(id);
                items.set(i,item);
                return new ResponseEntity<>(item, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //Del Remove Item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id){
        boolean removed=items.removeIf(i->i.getId().equals(id));
        if(removed){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
