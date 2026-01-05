package org.demo.snowcamp2026;

import org.demo.snowcamp2026.model.Good;

import java.util.List;

public interface GoodRepository {

    List<Good> findAll();

}
