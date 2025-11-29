public class PolicyHolder {

    private String policyId;
    private String name;
    private Double investmentAmount;
    private Integer yearsInForce;

    public PolicyHolder(String policyId, String name, Double investmentAmount, Integer yearsInForce) {
        this.policyId = policyId;
        this.name = name;
        this.investmentAmount = investmentAmount;
        this.yearsInForce = yearsInForce;
    }

    public String getPolicyId() {
        return policyId;
    }

    public void setPolicyId(String policyId) {
        this.policyId = policyId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getInvestmentAmount() {
        return investmentAmount;
    }

    public void setInvestmentAmount(Double investmentAmount) {
        this.investmentAmount = investmentAmount;
    }

    public Integer getYearsInForce() {
        return yearsInForce;
    }

    public void setYearsInForce(Integer yearsInForce) {
        this.yearsInForce = yearsInForce;
    }
}
