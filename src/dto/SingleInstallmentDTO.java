
package dto;

import java.time.LocalDate;

public class SingleInstallmentDTO {

    private String mobile;
    private int amt_given;
    private LocalDate dob;
    private LocalDate dor;
    private int interest;
    private int amt_to_be_return;
    private String collatoralType;
    private String collatoralInformation;

    // Private constructor

    private SingleInstallmentDTO(Builder b) {

        this.mobile = b.mobile;
        this.amt_given = b.amt_given;
        this.dob = b.dob;
        this.dor = b.dor;
        this.interest = b.interest;
        this.amt_to_be_return = b.amt_to_be_return;
        this.collatoralType = b.collatoralType;
        this.collatoralInformation = b.collatoralInformation;
    }

    // Builder class

    public static class Builder {

        private String mobile;
        private int amt_given;
        private LocalDate dob;
        private LocalDate dor;
        private int interest;
        private int amt_to_be_return;
        private String collatoralType;
        private String collatoralInformation;

        public Builder setMobile(String mobile) {
            this.mobile = mobile;
            return this;
        }

        public Builder setAmtGiven(int amt_given) {
            this.amt_given = amt_given;
            return this;
        }

        public Builder setDob(LocalDate dob) {
            this.dob = dob;
            return this;
        }

        public Builder setDor(LocalDate dor) {
            this.dor = dor;
            return this;
        }

        public Builder setInterest(int interest) {
            this.interest = interest;
            return this;
        }

        public Builder setAmtToBeReturn(int amt_to_be_return) {
            this.amt_to_be_return = amt_to_be_return;
            return this;
        }

        public Builder setCollatoralType(String collatoralType) {
            this.collatoralType = collatoralType;
            return this;
        }

        public Builder setCollatoralInformation(String collatoralInformation) {
            this.collatoralInformation = collatoralInformation;
            return this;
        }

        public SingleInstallmentDTO build() {
            return new SingleInstallmentDTO(this);
        }
    }

    // Getters

    public String getMobile() { return mobile; }

    public int getAmtGiven() { return amt_given; }

    public LocalDate getDob() { return dob; }

    public LocalDate getDor() { return dor; }

    public int getInterest() { return interest; }

    public int getAmtToBeReturn() { return amt_to_be_return; }

    public String getCollatoralType() { return collatoralType; }

    public String getCollatoralInformation() { return collatoralInformation; }

}
