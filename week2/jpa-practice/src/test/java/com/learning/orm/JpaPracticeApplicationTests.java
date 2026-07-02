package com.learning.orm;

import com.learning.orm.model.Nation;
import com.learning.orm.service.NationService;
import com.learning.orm.service.exception.NationNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class JpaPracticeApplicationTests {

    @Autowired
    private NationService nationService;

    @Test
    void contextLoads() {
    }

    @Test
    void testGetAllNations() {
        List<Nation> list = nationService.getAllNations();
        assertFalse(list.isEmpty());
    }

    @Test
    void testFindNation() throws NationNotFoundException {
        Nation nat = nationService.getNationByCode("IN");
        assertEquals("India", nat.getName());
    }
}
