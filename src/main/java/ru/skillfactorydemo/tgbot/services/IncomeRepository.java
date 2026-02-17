package ru.skillfactorydemo.tgbot.services;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.skillfactorydemo.tgbot.models.Income;

@Repository
public interface IncomeRepository extends JpaRepository<Income, Long> {
}