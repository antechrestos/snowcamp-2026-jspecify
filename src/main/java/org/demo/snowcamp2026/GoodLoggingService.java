package org.demo.snowcamp2026;

import org.demo.snowcamp2026.model.Good;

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
                String.join(", ", good.getIngredients().stream()
                        .map(String::toLowerCase)
                        .toList()
                )
        );
    }

}
