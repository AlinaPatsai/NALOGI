package com.example.var15.service;

import com.example.var15.dao.TaxHistoryDao;
import com.example.var15.domain.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaxHistoryServiceTest {
    @Mock TaxHistoryDao dao;
    @InjectMocks TaxHistoryService service;

    @Test
    void save_mapsResultToHistoryRecord() {
        AppUser user = new AppUser();
        user.setId(7);
        Taxpayer tp = new Taxpayer(5, "Иванов", "1234567890", 1);
        TaxResult r = new TaxResult(tp, 2024, new BigDecimal("1000"), new BigDecimal("130"),
                new BigDecimal("30"), new BigDecimal("100"));

        service.save(user, r);

        ArgumentCaptor<TaxHistory> cap = ArgumentCaptor.forClass(TaxHistory.class);
        verify(dao).insert(cap.capture());
        TaxHistory h = cap.getValue();
        assertEquals(7, h.getUserId());
        assertEquals(5, h.getTaxpayerId());
        assertEquals(2024, h.getCalcYear());          // поймал бы баг "this.year =- year"
        assertEquals(new BigDecimal("100"), h.getFinalTax());
        assertEquals(new BigDecimal("130"), h.getTotalTax());
    }

    @Test
    void getForUser_delegatesToDao() {
        List<TaxHistory> list = List.of(new TaxHistory());
        when(dao.findByUser(7)).thenReturn(list);
        assertEquals(list, service.getForUser(7));
    }
}
