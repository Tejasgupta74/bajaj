package com.example.bfhl.controller;
import org.springframework.web.bind.annotation.*;
import com.example.bfhl.dto.*;
import com.example.bfhl.service.*;

@RestController
public class BfhlController {
 private final BfhlService service;
 public BfhlController(BfhlService service){this.service=service;}

 @PostMapping("/bfhl")
 public ResponseDTO bfhl(@RequestBody RequestDTO request){
  return service.process(request);
 }
}