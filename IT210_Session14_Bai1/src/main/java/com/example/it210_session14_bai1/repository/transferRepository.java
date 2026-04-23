package com.example.it210_session14_bai1.repository;

import com.example.it210_session14_bai1.model.Account;
import com.example.it210_session14_bai1.model.Transfer;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Repository
@Transactional
@RequiredArgsConstructor
public class transferRepository implements ITransferRepository{
    private final SessionFactory sessionFactory;

    @Override
    public void banking(Long senderId, Long receiverId, Double amount) {
        Session session = sessionFactory.getCurrentSession();
        Account sender = session.get(Account.class, senderId);
        Account receiver = session.get(Account.class, receiverId);
        if(amount < 0){
            System.err.println("Số tiền chuyển không hợp lệ.");
        }
        if(sender.getBanlance() < amount){
            System.err.println("Số dư không đủ");
        }
        sender.setBanlance(sender.getBanlance() - amount);
        receiver.setBanlance(receiver.getBanlance() + amount);
        session.merge(sender);
        session.merge(receiver);

        Transfer transfer = new Transfer();
        transfer.setSender(sender);
        transfer.setReceiver(receiver);
        transfer.setAmount(amount);
        transfer.setTransferDate(LocalDateTime.now());
        session.persist(transfer);
    }

}