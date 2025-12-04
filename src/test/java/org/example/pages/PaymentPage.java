package org.example.pages;

import com.microsoft.playwright.Page;
import org.example.core.BasePage;
import org.example.models.PaymentCard;

public class PaymentPage extends BasePage {

    private final String nameOnCard = "input[name='name_on_card']";
    private final String cardNumber = "input[name='card_number']";
    private final String cvc = "input[name='cvc']";
    private final String expiryMonth = "input[name='expiry_month']";
    private final String expiryYear = "input[name='expiry_year']";
    private final String payAndConfirm = "button[data-qa='pay-button']";

    public PaymentPage(Page page) {
        super(page);
    }

    public void fillCard(PaymentCard card) {
        type(nameOnCard, card.getName());
        type(cardNumber, card.getNumber());
        type(cvc, card.getCvc());
        type(expiryMonth, card.getMonth());
        type(expiryYear, card.getYear());
        click(payAndConfirm);
    }
}
