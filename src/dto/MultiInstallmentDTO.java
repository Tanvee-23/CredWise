
package dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MultiInstallmentDTO {

    private String mobile;
    private int amount_given;
    private int amount_to_return;
    private int interest;
    private int num_installments;
    private String collateral_type;
    private String collateral_info;

    private List<Integer> installmentAmounts;
    private List<LocalDate> installmentDueDates;

    // Private constructor

    private MultiInstallmentDTO(Builder b) {

        this.mobile = b.mobile;
        this.amount_given = b.amount_given;
        this.amount_to_return = b.amount_to_return;
        this.interest = b.interest;
        this.num_installments = b.num_installments;
        this.collateral_type = b.collateral_type;
        this.collateral_info = b.collateral_info;

        this.installmentAmounts =
                new ArrayList<>(b.installmentAmounts);

        this.installmentDueDates =
                new ArrayList<>(b.installmentDueDates);
    }

    // Builder class

    public static class Builder {

        private String mobile;
        private int amount_given;
        private int amount_to_return;
        private int interest;
        private int num_installments;
        private String collateral_type;
        private String collateral_info;

        private List<Integer> installmentAmounts = new ArrayList<>();
        private List<LocalDate> installmentDueDates = new ArrayList<>();

        public Builder setMobile(String mobile) {
            this.mobile = mobile;
            return this;
        }

        public Builder setAmountGiven(int amount_given) {
            this.amount_given = amount_given;
            return this;
        }

        public Builder setAmountToReturn(int amount_to_return) {
            this.amount_to_return = amount_to_return;
            return this;
        }

        public Builder setInterest(int interest) {
            this.interest = interest;
            return this;
        }

        public Builder setNumInstallments(int num_installments) {
            this.num_installments = num_installments;
            return this;
        }

        public Builder setCollateralType(String collateral_type) {
            this.collateral_type = collateral_type;
            return this;
        }

        public Builder setCollateralInfo(String collateral_info) {
            this.collateral_info = collateral_info;
            return this;
        }

        public Builder addInstallment(int amount, LocalDate dueDate) {
            this.installmentAmounts.add(amount);
            this.installmentDueDates.add(dueDate);
            return this;
        }

        public MultiInstallmentDTO build() {
            return new MultiInstallmentDTO(this);
        }
    }

    // Getters

    public String getMobile() { return mobile; }

    public int getAmountGiven() { return amount_given; }

    public int getAmountToReturn() { return amount_to_return; }

    public int getInterest() { return interest; }

    public int getNumInstallments() { return num_installments; }

    public String getCollateralType() { return collateral_type; }

    public String getCollateralInfo() { return collateral_info; }

    public List<Integer> getInstallmentAmounts() {
        return new ArrayList<>(installmentAmounts);
    }

    public List<LocalDate> getInstallmentDueDates() {
        return new ArrayList<>(installmentDueDates);
    }
}
