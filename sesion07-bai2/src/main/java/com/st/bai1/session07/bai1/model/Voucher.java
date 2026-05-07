package com.st.bai1.session07.bai1.model;

public class Voucher {
    private String voucherCode;
    private int discontAmount;
    private boolean active;

    public Voucher(){

    }
    public Voucher(String voucherCode, int discountAmount, boolean active) {
        this.voucherCode = voucherCode;
        this.discontAmount = discountAmount;
        this.active = active;
    }

    public String getVoucherCode() {
        return voucherCode;
    }

    public void setVoucherCode(String voucherCode) {
        this.voucherCode = voucherCode;
    }

    public int getDiscontAmount() {
        return discontAmount;
    }

    public void setDiscountAmount(int discountAmount) {
        this.discontAmount = discountAmount;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
