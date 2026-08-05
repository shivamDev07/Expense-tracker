package com.example.ExpenseTracker.custom;

import com.example.ExpenseTracker.dto.CategoryExpenseDTO;
import com.example.ExpenseTracker.dto.ExpenseFilterRequest;
import com.example.ExpenseTracker.dto.MonthlyExpenseDTO;
import com.example.ExpenseTracker.entity.Expense;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.bson.Document;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.*;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ExpenseCustomRepositoryImpl implements ExpenseCustomRepository {

    private final MongoTemplate mongoTemplate;

    @Override
    public List<Expense> filterExpenses(String userId, ExpenseFilterRequest filterRequest) {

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

    @Override
    public List<MonthlyExpenseDTO> getMonthlyExpenses(String userId) {

        MatchOperation match = Aggregation.match(
                Criteria.where("userId").is(userId)
        );

        ProjectionOperation project = Aggregation.project()
                .andExpression("month(expenseDate)").as("month")
                .and("amount").as("amount");

        GroupOperation group = Aggregation.group("month")
                .sum("amount").as("total");

        SortOperation sort = Aggregation.sort(Sort.by("_id"));

        Aggregation aggregation = Aggregation.newAggregation(
                match,
                project,
                group,
                sort
        );

        AggregationResults<org.bson.Document> results =
                mongoTemplate.aggregate(
                        aggregation,
                        "expenses",
                        org.bson.Document.class
                );

        String[] months = {
                "",
                "Jan",
                "Feb",
                "Mar",
                "Apr",
                "May",
                "Jun",
                "Jul",
                "Aug",
                "Sep",
                "Oct",
                "Nov",
                "Dec"
        };

        List<MonthlyExpenseDTO> response = new ArrayList<>();

        for (org.bson.Document document : results.getMappedResults()) {

            Integer monthNumber = document.getInteger("_id");

            BigDecimal total =
                    new BigDecimal(document.get("total").toString());

            response.add(
                    new MonthlyExpenseDTO(
                            months[monthNumber],
                            total.doubleValue()
                    )
            );
        }

        return response;
    }

    @Override
    public List<CategoryExpenseDTO> getCategoryExpenses(String userId) {

        MatchOperation match = Aggregation.match(
                Criteria.where("userId").is(userId)
        );

        GroupOperation group = Aggregation.group("categoryId")
                .sum("amount")
                .as("total");

        SortOperation sort = Aggregation.sort(
                Sort.by(Sort.Direction.DESC, "total")
        );

        Aggregation aggregation = Aggregation.newAggregation(
                match,
                group,
                sort
        );

        AggregationResults<Document> results =
                mongoTemplate.aggregate(
                        aggregation,
                        "expenses",
                        Document.class
                );

        List<CategoryExpenseDTO> response = new ArrayList<>();

        for (Document document : results.getMappedResults()) {

            String categoryId = document.getString("_id");

            BigDecimal total =
                    new BigDecimal(
                            document.get("total").toString()
                    );

            response.add(
                    new CategoryExpenseDTO(
                            categoryId,
                            total
                    )
            );
        }

        return response;
    }
}
