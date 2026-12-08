package cp.accont_tools.entity;

public class RentReport {

	private Company carrier;
	private String month;
	private Double cprent;
	private Double total;
	
	public RentReport(Company carrier, String month, Double cprent, Double total) {
		super();
		this.carrier = carrier;
		this.month = month;
		this.cprent = cprent;
		this.total = total;
	}

	public Company getCarrier() {
		return carrier;
	}

	public void setCarrier(Company carrier) {
		this.carrier = carrier;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public Double getCprent() {
		return cprent;
	}

	public void setCprent(Double cprent) {
		this.cprent = cprent;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}
	

}
