package com.example.var15.service;

import com.example.var15.dao.*;
import com.example.var15.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/** CRUD-сервисы: save() должен выбирать insert/update по id, остальное — делегирование в DAO. */
@ExtendWith(MockitoExtension.class)
class CrudServicesTest {

    @Nested
    class TaxpayerServiceTests {
        @Mock TaxpayerDao dao;
        TaxpayerService service;
        @BeforeEach void init() { service = new TaxpayerService(dao); }

        @Test void save_newEntity_inserts() {
            Taxpayer t = new Taxpayer(0, "Иванов", "1234567890", 0);
            service.save(t);
            verify(dao).insert(t);
            verify(dao, never()).update(any());
        }
        @Test void save_existingEntity_updates() {
            Taxpayer t = new Taxpayer(3, "Иванов", "1234567890", 0);
            service.save(t);
            verify(dao).update(t);
            verify(dao, never()).insert(any());
        }
        @Test void isInnTaken_delegates() {
            when(dao.existsByInnExceptId("1234567890", 3)).thenReturn(true);
            assertTrue(service.isInnTaken("1234567890", 3));
        }
        @Test void getAllGetByIdDelete_delegate() {
            when(dao.findAll()).thenReturn(List.of(new Taxpayer()));
            when(dao.findById(1)).thenReturn(null);
            assertEquals(1, service.getAll().size());
            assertNull(service.getById(1));
            service.delete(1);
            verify(dao).delete(1);
        }
    }

    @Nested
    class IncomeServiceTests {
        @Mock IncomeDao dao;
        IncomeService service;
        @BeforeEach void init() { service = new IncomeService(dao); }

        @Test void save_newEntity_inserts() {
            Income i = new Income();
            service.save(i);
            verify(dao).insert(i);
        }
        @Test void save_existingEntity_updates() {
            Income i = new Income(); i.setId(2);
            service.save(i);
            verify(dao).update(i);
        }
        @Test void delete_delegates() { service.delete(2); verify(dao).delete(2); }
    }

    @Nested
    class DeductionServiceTests {
        @Mock DeductionDao dao;
        DeductionService service;
        @BeforeEach void init() { service = new DeductionService(dao); }

        @Test void save_newEntity_inserts() {
            Deduction d = new Deduction();
            service.save(d);
            verify(dao).insert(d);
        }
        @Test void save_existingEntity_updates() {
            Deduction d = new Deduction(); d.setId(4);
            service.save(d);
            verify(dao).update(d);
        }
    }

    @Nested
    class IncomeTypeServiceTests {
        @Mock IncomeTypeDao dao;
        IncomeTypeService service;
        @BeforeEach void init() { service = new IncomeTypeService(dao); }

        @Test void save_newEntity_inserts() {
            IncomeType t = new IncomeType();
            service.save(t);
            verify(dao).insert(t);
        }
        @Test void save_existingEntity_updates() {
            IncomeType t = new IncomeType(); t.setId(9);
            service.save(t);
            verify(dao).update(t);
        }
    }
}
