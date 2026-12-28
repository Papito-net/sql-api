package ru.netology.test;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.netology.api.APIHelper;
import ru.netology.data.DataHelper;
import ru.netology.data.SQLHelper;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MoneyTransferApiTest {
    private static String token;

    @BeforeAll
    static void setUpAll() {
        var authInfo = DataHelper.getAuthInfo();
        APIHelper.login(authInfo, 200);
        var code = SQLHelper.getVerificationCode();
        var verificationInfo = new DataHelper.VerificationInfo(authInfo.login(), code);
        token = APIHelper.verifyAndGetToken(verificationInfo);
    }

    @AfterAll
    static void tearDownAll() {
        SQLHelper.cleanDatabase();
    }

    @Test
    void shouldTransferMoneyBetweenOwnCards() {
        var firstCard = DataHelper.getFirstCardNumber();
        var secondCard = DataHelper.getSecondCardNumber();

        int firstBalanceBefore = SQLHelper.getCardBalance(firstCard);
        int secondBalanceBefore = SQLHelper.getCardBalance(secondCard);
        int amount = 5000;

        var transferInfo = new DataHelper.TransferInfo(firstCard, secondCard, amount);
        APIHelper.transfer(token, transferInfo, 200);

        int firstBalanceAfter = SQLHelper.getCardBalance(firstCard);
        int secondBalanceAfter = SQLHelper.getCardBalance(secondCard);

        assertEquals(firstBalanceBefore - amount, firstBalanceAfter);
        assertEquals(secondBalanceBefore + amount, secondBalanceAfter);
    }

    @Test
    void shouldNotTransferAmountExceedingBalance() {
        var firstCard = DataHelper.getFirstCardNumber();
        var secondCard = DataHelper.getSecondCardNumber();

        int firstBalanceBefore = SQLHelper.getCardBalance(firstCard);
        int secondBalanceBefore = SQLHelper.getCardBalance(secondCard);
        int invalidAmount = firstBalanceBefore + 5000;

        var transferInfo = new DataHelper.TransferInfo(firstCard, secondCard, invalidAmount);
        APIHelper.transfer(token, transferInfo, 400);

        assertEquals(firstBalanceBefore, SQLHelper.getCardBalance(firstCard));
        assertEquals(secondBalanceBefore, SQLHelper.getCardBalance(secondCard));
    }

    @Test
    void shouldNotTransferNegativeAmount() {
        var firstCard = DataHelper.getFirstCardNumber();
        var secondCard = DataHelper.getSecondCardNumber();

        int firstBalanceBefore = SQLHelper.getCardBalance(firstCard);
        int secondBalanceBefore = SQLHelper.getCardBalance(secondCard);

        var transferInfo = new DataHelper.TransferInfo(firstCard, secondCard, -1000);
        APIHelper.transfer(token, transferInfo, 400);

        assertEquals(firstBalanceBefore, SQLHelper.getCardBalance(firstCard));
        assertEquals(secondBalanceBefore, SQLHelper.getCardBalance(secondCard));
    }
}