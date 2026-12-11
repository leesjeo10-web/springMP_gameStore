package org.example.mp_webgamestore.controller;

import jakarta.validation.Valid;
import org.example.mp_webgamestore.entity.Item;
import org.example.mp_webgamestore.repository.ItemRepository;
import org.example.mp_webgamestore.service.ItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class ItemController {
    private final ItemService service;
    private final ItemRepository repository;

    public ItemController(ItemService service, ItemRepository repository) {
        this.service = service;
        this.repository = repository;
    }

//    @GetMapping("/discount")
//    public String discount(@RequestParam int price){
//        return service.discount(price)+"원 입니다.";
//    }
    @GetMapping("/items")
    public List<Item> finds(){
        return repository.findAll();
    }
    @GetMapping("/item/{id}")
    public Optional<Item> findOne(@PathVariable Long id){
        return repository.findById(id);
    }
    @PutMapping("/item/{id}")
    public String  update(@PathVariable Long id, @Valid @RequestBody Item item){
        if(!repository.existsById(id)){
            return "존재하지 않는 아이템입니다.";
        }
        item.setId(id);
        repository.save(item);
        return id+"가 수정 되었습니다.";
    };
    @DeleteMapping("/item/{id}")
    public String deleteItem(@PathVariable Long id){
        if(!repository.existsById(id)){
            return "존재하지 않는 아이템입니다.";
        }
        repository.deleteById(id);
        return id+"가 삭제되었습니다.";
    }

    @GetMapping("/items/name")
    public List<Item> selectOne(@RequestParam String name){
        return repository.findByName(name);
    }

    @GetMapping("/items/search")
    public List<Item> search(@RequestParam(defaultValue = "500") int max){
        List<Item> list = new ArrayList<Item>();
        for ( Item i:repository.findAll()){
            if(i.getPrice()<=max){
                list.add(i);
            }
        }
        return list;
    }
    @PostMapping("/items")
    public String save(@Valid @RequestBody Item item){
        item.setId(null);
        repository.save(item);
        return item.getName()+"(이)가 등록되었습니다.";
    }
}
