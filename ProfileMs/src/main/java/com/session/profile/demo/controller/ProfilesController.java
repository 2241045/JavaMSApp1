package com.session.profile.demo.controller;


import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.session.profile.demo.services.AccountHolderService;
import com.session.profile.demo.exceptions.AccountHolderException;
import com.session.profile.demo.entities.AccountHolder;

@RestController
@RequestMapping("/")
public class ProfilesController {

    @Autowired
    private AccountHolderService ahService;
    @GetMapping
    public ResponseEntity<List<AccountHolder>> getAll(){
        return ResponseEntity.ok(ahService.getAll());
    }
    @GetMapping("/{ahId}")
    public ResponseEntity<AccountHolder> getById(@PathVariable("ahId")Long ahId){
        AccountHolder ah = ahService.getById(ahId);
        return ah!=null?ResponseEntity.ok(ah):new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping("/{ahId}/exists")
    public ResponseEntity<Boolean> existsById(@PathVariable("ahId")Long ahId){
        return ResponseEntity.ok(ahService.existsById(ahId));
    }
    @PostMapping
    public ResponseEntity<AccountHolder> add(
            @RequestBody @Valid AccountHolder ah,BindingResult bindingResult) throws AccountHolderException{
        if(bindingResult.hasErrors()) {
            throw new AccountHolderException(bindingResult.getAllErrors().stream()
                    .map(err -> err.getDefaultMessage()).reduce("",(m1,m2)->m1+","+m2));
        }
        return new ResponseEntity<>(ahService.add(ah),HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<AccountHolder> update(
            @RequestBody @Valid AccountHolder ah,
            BindingResult bindingResult) throws AccountHolderException {

        if (bindingResult.hasErrors()) {
            throw new AccountHolderException(
                    bindingResult.getAllErrors()
                            .stream()
                            .map(err -> err.getDefaultMessage())
                            .reduce((m1, m2) -> m1 + "," + m2)
                            .orElse(null)
            );
        }

        return new ResponseEntity<>(ahService.update(ah), HttpStatus.ACCEPTED);
    }

//    @DeleteMapping("/{ahId}")
    @DeleteMapping("/delete")
    public ResponseEntity<Void> delete()
            throws AccountHolderException {

//        ahService.deleteById(ahId);
        ahService.deleteAll();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{ahId}")
    public ResponseEntity<Void> delebyid(@PathVariable Long ahId) throws AccountHolderException {
        ahService.deleteById(ahId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}