package cp.accont_tools.entity;

public class RentReportTotals {
	
	private String period;
	private Double total;
	
	public RentReportTotals(String period, Double total) {
		super();
		this.period = period;
		this.total = total;
	}
	
	public String getPeriod() {
		return period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}
	public Double getTotal() {
		return total;
	}
	public void setTotal(Double total) {
		this.total = total;
	}

}
