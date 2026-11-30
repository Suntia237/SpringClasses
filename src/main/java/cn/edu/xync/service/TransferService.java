package cn.edu.xync.service;

import org.springframework.transaction.annotation.Transactional;

public interface TransferService {
    @Transactional
    void transfer(String out, String in, Integer money);
}
