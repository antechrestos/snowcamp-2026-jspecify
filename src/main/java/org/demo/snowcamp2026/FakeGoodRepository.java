package org.demo.snowcamp2026;

import org.demo.snowcamp2026.model.Beverage;
import org.demo.snowcamp2026.model.Good;

import java.util.List;

public class FakeGoodRepository implements GoodRepository {
    @Override
    public List<Good> findAll() {
        return List.of(
                new Beverage("ChartreuseVerte", "La chartreuse verte (55°)", List.of("Sucre", "Plantes", "Alcool")),
                new Beverage("ChartreuseJaune", "La chartreuse jaune (43°)", List.of("Sucre", "Plantes", "Alcool")),
                new Beverage("Pastis51", "Le pastis 51 (45°)", List.of("Anis", "Fenouil", "Alcool")),
//                new Beverage("Eau", "Eau du robinet", null),
//                new Beverage("Alcool90", "Alcool 90 (90°)", java.util.Arrays.asList("Alcool", null)),
                new Beverage("CocaCola", "Le coca cola", List.of("Sucre", "Caramel", "Cola"))
        );
    }
}
