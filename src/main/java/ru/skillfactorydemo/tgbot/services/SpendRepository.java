package ru.skillfactorydemo.tgbot.services;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.skillfactorydemo.tgbot.models.Spend;

@Repository
public interface SpendRepository extends JpaRepository<Spend, Long> {
}