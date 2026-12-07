package dto;

import java.sql.Date;


public class BorrowerDTO {

	private String name;
    private String address;
    private String city;
    private String mobile;
    private Date dob;
    private String alt_contact;
    private String guarantor_name;
    private String contact;
    private String occupation;
    private String annual_income;
    private String work_add;
    private String info;

    // Private constructor
    private BorrowerDTO(Builder b) {
        this.name = b.name;
        this.address = b.address;
        this.city = b.city;
        this.mobile = b.mobile;
        this.dob = b.dob;
        this.alt_contact = b.alt_contact;
        this.guarantor_name = b.guarantor_name;
        this.contact = b.contact;
        this.occupation = b.occupation;
        this.annual_income = b.annual_income;
        this.work_add = b.work_add;
        this.info = b.info;
    }

    // Builder class
    public static class Builder {

        private String name;
        private String address;
        private String city;
        private String mobile;
        private Date dob;
        private String alt_contact;
        private String guarantor_name;
        private String contact;
        private String occupation;
        private String annual_income;
        private String work_add;
        private String info;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setAddress(String address) {
            this.address = address;
            return this;
        }

        public Builder setCity(String city) {
            this.city = city;
            return this;
        }

        public Builder setMobile(String mobile) {
            this.mobile = mobile;
            return this;
        }

        public Builder setDob(Date dob) {
            this.dob = dob;
            return this;
        }

        public Builder setAltContact(String alt_contact) {
            this.alt_contact = alt_contact;
            return this;
        }

        public Builder setGuarantorName(String guarantor_name) {
            this.guarantor_name = guarantor_name;
            return this;
        }

        public Builder setContact(String contact) {
            this.contact = contact;
            return this;
        }

        public Builder setOccupation(String occupation) {
            this.occupation = occupation;
            return this;
        }

        public Builder setAnnualIncome(String annual_income) {
            this.annual_income = annual_income;
            return this;
        }

        public Builder setWorkAdd(String work_add) {
            this.work_add = work_add;
            return this;
        }

        public Builder setInfo(String info) {
            this.info = info;
            return this;
        }

        public BorrowerDTO build() {
            return new BorrowerDTO(this);
        }
    }

    // Getters
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getCity() { return city; }
    public String getMobile() { return mobile; }
    public Date getDob() { return dob; }
    public String getAltContact() { return alt_contact; }
    public String getGuarantorName() { return guarantor_name; }
    public String getContact() { return contact; }
    public String getOccupation() { return occupation; }
    public String getAnnualIncome() { return annual_income; }
    public String getWorkAdd() { return work_add; }
    public String getInfo() { return info; }

	
	
}
