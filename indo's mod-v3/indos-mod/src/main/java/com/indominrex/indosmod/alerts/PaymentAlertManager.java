package com.indominrex.indosmod.alerts;

import com.indominrex.indosmod.config.ModConfig;

public class PaymentAlertManager {
    private final ModConfig config;

    public PaymentAlertManager(ModConfig config) {
        this.config = config;
    }

    /**
     * Triggers a theme-styled cutscene only for qualifying incoming payments.
     * Outgoing payments never trigger a cutscene.
     */
    public void onIncomingPayment(String payerName, long amount) {
        if (!config.bigPaymentCutscenes || amount < 500_000_000L) {
            return;
        }
        String displayPayer = config.showPayerNameOnCutscene ? payerName : "Anonymous";
        System.out.println("[" + config.activeTheme.brandTitle + "] Incoming cutscene: +$" + amount + " from " + displayPayer);
    }

    public void onOutgoingPayment(String recipientName, long amount) {
        // Strictly no cutscene for outgoing payments; quiet chat log only.
        System.out.println("[" + config.activeTheme.brandTitle + "] Paid $" + amount + " to " + recipientName);
    }
}
