package org.demo.snowcamp2026;

public class Snowcamp2026Application {


    public static void main(String[] args) {
//        SpringApplication.run(Snowcamp2026Application.class, args);
        new GoodLoggingService(new FakeGoodRepository()).logGoods();
    }



//    @Bean
//    public GoodRepository fakeGoodRepository() {
//        return new FakeGoodRepository();
//    }
//
//    @Bean
//    public CommandLineRunner commandLineRunner(GoodRepository goodRepository) {
//        return args -> new GoodLoggingService(goodRepository).logGoods();
//    }
}
