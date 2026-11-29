package com.myblog.dto;

import java.util.List;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public class PageResult<T> {
    private List<T> items;
    private long total;
    private long page;
    private long size;

    public static <T> PageResult<T> of(Page<T> mpPage){
        PageResult<T> res = new PageResult<>();
        res.items = mpPage.getRecords();
        res.total = mpPage.getTotal();
        res.page = mpPage.getCurrent();
        res.size = mpPage.getSize();
        return res;
    }

    public List<T> getItems() {
        return items;
    }

    public long getTotal() {
        return total;
    }

    public long getPage() {
        return page;
    }

    public long getSize() {
        return size;
    }
}
