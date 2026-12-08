package cp.accont_tools.entity;

import java.io.Serializable;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name = "realizations")
@NamedQueries({
	@NamedQuery(name = "Realization.findByRtype", query = "SELECT r FROM Realization r WHERE r.rtype=:rtype"),
	@NamedQuery(name = "Realization.findByDoc", query = "SELECT r FROM Realization r WHERE r.docid=:doc AND cash_sum+bank_summ<>0.00"),
	@NamedQuery(name = "Realization.findByDocRtype", query = "SELECT r FROM Realization r WHERE r.docid=:doc AND r.rtype=:rtype"),
	@NamedQuery(name = "Realization.findNoEmpty", query = "SELECT r FROM Realization r WHERE cash_sum<>0.00 AND bank_summ<>0.00"),
	@NamedQuery(name = "Realization.findByPeriod", query = "SELECT r FROM Realization r WHERE  r.cash_sum+r.bank_summ>0.00 AND r.docid.actdate<=:last AND r.docid.lastdate>=:first")
})
@NamedNativeQueries({
	@NamedNativeQuery(name = "Realization.updateCompanyId", query = "UPDATE realizations, companies SET realizations.carrierid = companies.id "
			+ "WHERE realizations.carrier=companies.shortname"),
	@NamedNativeQuery(name = "Realization.updateById", query = "UPDATE realizations SET realizations.carrierid=:carrierId WHERE realizations.id = :realId")
})

public class Realization implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Basic(optional = false)
	@Column(name = "id")
	private Integer id;
	@JoinColumn(name = "docid", referencedColumnName = "id")
	@ManyToOne(fetch = FetchType.EAGER)
	private Doc docid;
	private String month;
	private String carrier;
	@JoinColumn(name = "carrierid", referencedColumnName = "id")
	@ManyToOne(fetch = FetchType.EAGER)
	private Company carrierid;
	@Column(name = "cash_count", columnDefinition = "Double(10,2) default '0.00'")
	private Double cash_count;
	@Column(name = "cash_sum", columnDefinition = "Double(10,2) default '0.00'")
	private Double cash_sum;
	@Column(name = "cash_percent", columnDefinition = "Double(10,2) default '0.00'")
	private Double cash_percent;
	@Column(name = "cash_cprent", columnDefinition = "Double(10,2) default '0.00'")
	private Double cash_cprent;
	@Column(name = "cash_sbtrent", columnDefinition = "Double(10,2) default '0.00'")
	private Double cash_sbtrent;
	@Column(name = "bank_count", columnDefinition = "Double(10,2) default '0.00'")
	private Double bank_count;
	@Column(name = "bank_summ", columnDefinition = "Double(10,2) default '0.00'")
	private Double bank_summ;
	@Column(name = "bank_percent", columnDefinition = "Double(10,2) default '0.00'")
	private Double bank_percent;
	@Column(name = "bank_cprent", columnDefinition = "Double(10,2) default '0.00'")
	private Double bank_cprent;
	@Column(name = "bank_sbtrent", columnDefinition = "Double(10,2) default '0.00'")
	private Double bank_sbtrent;
	@Column(name = "bank_sbrent", columnDefinition = "Double(10,2) default '0.00'")
	private Double bank_sbrent;
	@Column(name = "bank_ecvrent", columnDefinition = "Double(10,2) default '0.00'")	
	private Double bank_ecvrent; 
	@Column(name = "cprent", columnDefinition = "Double(10,2) default '0.00'")
	private Double cprent;
	@Column(name = "rtype")
	private Integer rtype;


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Doc getDocid() {
		return docid;
	}

	public void setDocid(Doc docid) {
		this.docid = docid;
	}
	

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getCarrier() {
		return carrier;
	}

	public void setCarrier(String carrier) {
		this.carrier = carrier;
	}


	public Company getCarrierid() {
		return carrierid;
	}

	public void setCarrierid(Company carrierid) {
		this.carrierid = carrierid;
	}

	public Double getCash_count() {
		return cash_count;
		
	}

	public void setCash_count(Double cash_count) {
		this.cash_count = cash_count;
	}

	public Double getCash_sum() {
		return cash_sum;
		
	}

	public void setCash_sum(Double cash_sum) {
		this.cash_sum = cash_sum;
	}
	
	

	public Double getCash_percent() {
		return cash_percent;
	}

	public void setCash_percent(Double cash_percent) {
		this.cash_percent = cash_percent;
	}

	public Double getCash_cprent() {
		return cash_cprent;
		
	}

	public void setCash_cprent(Double cash_cprent) {
		this.cash_cprent = cash_cprent;
	}

	public Double getCash_sbtrent() {
		return cash_sbtrent;
		
	}

	public void setCash_sbtrent(Double cash_sbtrent) {
		this.cash_sbtrent = cash_sbtrent;
	}

	public Double getBank_count() {
		return bank_count;
		
	}

	public void setBank_count(Double bank_count) {
		this.bank_count = bank_count;
	}

	public Double getBank_summ() {
		return bank_summ;
		
	}

	public void setBank_summ(Double bank_summ) {
		this.bank_summ = bank_summ;
	}

	public Double getBank_percent() {
		return bank_percent;
	}

	public void setBank_percent(Double bank_percent) {
		this.bank_percent = bank_percent;
	}

	public Double getBank_cprent() {
		return bank_cprent;
		//return Precision.round(bank_cprent, 2);
	}

	public void setBank_cprent(Double bank_cprent) {
		this.bank_cprent = bank_cprent;
	}

	public Double getBank_sbtrent() {
		return bank_sbtrent;
		//return Precision.round(bank_sbtrent, 2);
	}

	public void setBank_sbtrent(Double bank_sbtrent) {
		this.bank_sbtrent = bank_sbtrent;
	}

	public Double getBank_sbrent() {
		return bank_sbrent;		
		//return Precision.round(bank_sbrent, 2);
	}

	public void setBank_sbrent(Double bank_sbrent) {
		this.bank_sbrent = bank_sbrent;
	}

	public Double getBank_ecvrent() {
		return bank_ecvrent;
		//return Precision.round(bank_ecvrent, 2);
	}

	public void setBank_ecvrent(Double bank_ecvrent) {
		this.bank_ecvrent = bank_ecvrent;
	}
	
	
	public Double getCprent() {
		return cprent;
	}

	public void setCprent(Double cprent) {
		this.cprent = cprent;
	}

	public Integer getRtype() {
		return rtype;
	}

	public void setRtype(Integer rtype) {
		this.rtype = rtype;
	}

}
