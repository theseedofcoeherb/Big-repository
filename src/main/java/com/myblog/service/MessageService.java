package com.myblog.service;
import com.myblog.dto.PageResult;
import com.myblog.model.Message;
import com.myblog.model.MessageRequest;
import com.myblog.repository.MessageRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.myblog.repository.MessageMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

@Service
public class MessageService extends ServiceImpl<MessageMapper, Message> {

    public PageResult<Message> search(String keyword, long page, long size){
        LambdaQueryWrapper<Message> qw = new LambdaQueryWrapper<>();

        if(keyword != null && !keyword.trim().isEmpty()){
            qw.like(Message::getContent, keyword);
        }

        Page<Message> mpPage = this.baseMapper.selectPage(new Page<>(page, size), qw);

        return PageResult.of(mpPage);
    }
}

//@Service
//public class MessageService {
//    private final MessageMapper messageMapper;
//
//    public MessageService(MessageMapper messageMapper) {
//        this.messageMapper = messageMapper;
//    }
//
//    public Message create(Message msg){
//        messageMapper.insert(msg);
//        return msg;
//    }
//
//    public List<Message> findAll(){
//        return messageMapper.selectList(null);
//    }
//
//    public Optional<Message> findById(Long id){
//        return Optional.ofNullable(messageMapper.selectById(id));
//    }
//
//}


