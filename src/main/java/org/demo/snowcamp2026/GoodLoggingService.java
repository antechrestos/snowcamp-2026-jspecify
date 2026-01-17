package org.demo.snowcamp2026;

import org.demo.snowcamp2026.model.Good;

import java.util.Objects;
import java.util.function.Predicate;

public class GoodLoggingService {

    private final GoodRepository goodRepository;

    public GoodLoggingService(GoodRepository goodRepository) {
        this.goodRepository = goodRepository;
    }

    public void logGoods() {
        System.out.println("Goods:");
        goodRepository.findAll()
                .forEach(GoodLoggingService::logGood);
    }

    private static void logGood(Good good) {
        System.out.printf(
                "%s (%s) contains [%s]\n",
                good.getDescription().toLowerCase(),
                good.getName(),
                good.getIngredients() != null ?String.join(", ", good.getIngredients().stream()
                        .filter(Predicate.not(Objects::isNull))
                        .map(String::toLowerCase)
                        .toList()
                ) : ""
        );
    }

}
