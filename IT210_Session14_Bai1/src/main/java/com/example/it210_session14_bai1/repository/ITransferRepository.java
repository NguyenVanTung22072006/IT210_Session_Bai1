package com.example.it210_session14_bai1.repository;

public interface ITransferRepository {
    void banking(Long senderId, Long receiverId, Double amount);
}