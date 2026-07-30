package com.example.ExpenseTracker.custom;

import com.example.ExpenseTracker.dto.ExpenseFilterRequest;
import com.example.ExpenseTracker.entity.Expense;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ExpenseCustomRepositoryImpl implements ExpenseCustomRepository {

    private final MongoTemplate mongoTemplate;

    @Override
    public List<Expense> filterExpenses(
            String userId,
            ExpenseFilterRequest filterRequest) {

        Query query = new Query();

        // Always fetch only logged-in user's expenses
        query.addCriteria(Criteria.where("userId").is(userId));

        // Category Filter
        if (filterRequest.getCategoryId() != null &&
                !filterRequest.getCategoryId().isBlank()) {

            query.addCriteria(
                    Criteria.where("categoryId")
                            .is(filterRequest.getCategoryId())
            );
        }

        // Date Range Filter
        if (filterRequest.getStartDate() != null &&
                filterRequest.getEndDate() != null) {

            query.addCriteria(
                    Criteria.where("expenseDate")
                            .gte(filterRequest.getStartDate())
                            .lte(filterRequest.getEndDate())
            );
        }

        // Amount Range Filter
        if (filterRequest.getMinAmount() != null &&
                filterRequest.getMaxAmount() != null) {

            query.addCriteria(
                    Criteria.where("amount")
                            .gte(filterRequest.getMinAmount())
                            .lte(filterRequest.getMaxAmount())
            );
        }

        return mongoTemplate.find(query, Expense.class);
    }
}
