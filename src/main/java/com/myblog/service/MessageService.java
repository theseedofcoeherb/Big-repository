package com.myblog.service;

import com.myblog.model.Message;
import com.myblog.model.MessageRequest;
import com.myblog.repository.MessageRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.myblog.repository.MessageMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;

@Service
public class MessageService {
    private final MessageMapper messageMapper;

    public MessageService(MessageMapper messageMapper) {
        this.messageMapper = messageMapper;
    }

    public Message create(Message msg){
        messageMapper.insert(msg);
        return msg;
    }

    public List<Message> findAll(){
        return messageMapper.selectList(null);
    }

    public Optional<Message> findById(Long id){
        return Optional.ofNullable(messageMapper.selectById(id));
    }

}


