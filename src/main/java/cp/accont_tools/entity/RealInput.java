package cp.accont_tools.entity;

public class RealInput {
 

	
	private String carrier;
    private String realdate;
    private Double bank_summ;
    private Double bank_count;
    private Double cash_summ;
    private Double cash_count;
    private Double cprent;
    private Integer rtype;
    

	public Integer getRtype() {
		return rtype;
	}

	public void setRtype(Integer rtype) {
		this.rtype = rtype;
	}

	public String getCarrier() {
        return carrier;
    }

    public void setCarrier(String carrier) {
        this.carrier = carrier;
    }

    public String getRealdate() {
        return realdate;
    }

    public void setRealdate(String realdate) {
        this.realdate = realdate;
    }

    public Double getBank_summ() {
        return bank_summ;
    }

    public void setBank_summ(Double bank_summ) {
        this.bank_summ = bank_summ;
    }

    public Double getBank_count() {
        return bank_count;
    }

    public void setBank_count(Double bank_count) {
        this.bank_count = bank_count;
    }

    public Double getCash_summ() {
        return cash_summ;
    }

    public void setCash_summ(Double cash_summ) {
        this.cash_summ = cash_summ;
    }

    public Double getCash_count() {
        return cash_count;
    }

    public void setCash_count(Double cash_count) {
        this.cash_count = cash_count;
    }

	public Double getCprent() {
		return cprent;
	}

	public void setCprent(Double cprent) {
		this.cprent = cprent;
	}
   
    
    
}
