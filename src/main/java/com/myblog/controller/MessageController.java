package com.myblog.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import com.myblog.dto.PageResult;
import com.myblog.model.Message;import com.myblog.service.MessageService;

@RestController
public class MessageController {

    @Resource
    private MessageService messageService;

    @GetMapping("/messages")
    public PageResult<Message> list(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false, defaultValue = "1") long page,
            @RequestParam(required = false, defaultValue = "5") long size
    ){
        return messageService.search(keyword, page, size);
    }
}

//import com.myblog.model.Message;
//import com.myblog.model.MessageRequest;
//import com.myblog.service.MessageService;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//public class MessageController {
//    private final MessageService messageService;
//    public MessageController(MessageService messageService){
//
//        this.messageService = messageService;
//    }
//
//    @PostMapping("/messages")
//    public Message create(@RequestBody MessageRequest request){
//        Message msg =new Message();
//        msg.setContent(request.getContent());
//        return messageService.create(msg);
//    }
//
//    @GetMapping("/messages")
//    public List<Message> listAll(){
//        return messageService.findAll();
//    }
//
//    @GetMapping("/messages/{id}")
//    public Message getOne(@PathVariable Long id){
//        return messageService.findById(id)
//                .orElseThrow(() -> new RuntimeException("找不到"));
//    }
//}




