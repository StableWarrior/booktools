package cp.accont_tools.entity;



import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

/**
 *
 * @author Дильбази Урфан
 */

@Entity
@Table(name = "inputdoc")
@NamedQueries({
	@NamedQuery(name = "InputDoc.findByDate", query = "SELECT i FROM InputDoc i WHERE i.cdate=:cdate"),
	@NamedQuery(name = "InputDoc.findFermByDate", query = "SELECT i FROM InputDoc i WHERE i.cdate=:cdate AND i.loga=true"),
	@NamedQuery(name = "InputDoc.findAstralByDate", query = "SELECT i FROM InputDoc i WHERE i.cdate=:cdate AND i.logb=true"),
	@NamedQuery(name = "InputDoc.findAllByPeriod", query = "SELECT i FROM InputDoc i WHERE i.cdate>=:fdate AND i.cdate<=:ldate"),
	@NamedQuery(name = "InputDoc.findFermByPeriod", query = "SELECT i FROM InputDoc i WHERE i.cdate>=:fdate AND i.cdate<=:ldate AND i.loga=true"),
	@NamedQuery(name = "InputDoc.findAstralByPeriod", query = "SELECT i FROM InputDoc i WHERE i.cdate>=:fdate AND i.cdate<=:ldate AND i.loga=true")
})
public class InputDoc implements Serializable{

	private static final long serialVersionUID = 1767206034933731594L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	private String merchand;
	private String merchfull;
    private Double quantity;
    private Double revsum;
    private Double returnquant;
    private Double returnsum;
    private Double revenue;
    private Double cash;
    private Double bank;
    private Double lastdate;
    @Column(name = "strdate")
    private String strDate;
    @Column(name = "cdate")
    @Temporal(TemporalType.DATE)
    private Date cdate;
    @Column(name = "rownum")
    private Integer rowNum;
    private Boolean loga;
    private Boolean logb;
    private Boolean logc;
    


	public InputDoc() {

	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMerchand() {
        return merchand;
    }

    public void setMerchand(String merchand) {
        this.merchand = merchand;
    }
    

    public String getMerchfull() {
		return merchfull;
	}

	public void setMerchfull(String merchfull) {
		this.merchfull = merchfull;
	}

	public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public Double getRevsum() {
        return revsum;
    }

    public void setRevsum(Double revsum) {
        this.revsum = revsum;
    }

    public Double getReturnquant() {
        return returnquant;
    }

    public void setReturnquant(Double returnquant) {
        this.returnquant = returnquant;
    }

    public Double getReturnsum() {
        return returnsum;
    }

    public void setReturnsum(Double returnsum) {
        this.returnsum = returnsum;
    }

    public Double getRevenue() {
        return revenue;
    }

    public void setRevenue(Double revenue) {
        this.revenue = revenue;
    }

    public Double getCash() {
        return cash;
    }

    public void setCash(Double cash) {
        this.cash = cash;
    }

    public Double getBank() {
        return bank;
    }

    public void setBank(Double bank) {
        this.bank = bank;
    }

    public Double getLastdate() {
        return lastdate;
    }

    public void setLastdate(Double lastdate) {
        this.lastdate = lastdate;
    }

    public String getStrDate() {
        return strDate;
    }

    public void setStrDate(String strDate) {
        this.strDate = strDate;
    }

    public Date getCdate() {
		return cdate;
	}

	public void setCdate(Date cdate) {
		this.cdate = cdate;
	}

	public Integer getRowNum() {
        return rowNum;
    }

    public void setRowNum(Integer rowNum) {
        this.rowNum = rowNum;
    }
    

    public Boolean getLoga() {
		return loga;
	}

	public void setLoga(Boolean loga) {
		this.loga = loga;
	}
	

	public Boolean getLogb() {
		return logb;
	}

	public void setLogb(Boolean logb) {
		this.logb = logb;
	}

	public Boolean getLogc() {
		return logc;
	}

	public void setLogc(Boolean logc) {
		this.logc = logc;
	}

	@Override
    public String toString() {
        return "merchand:"+merchand+" quantity:"+quantity+" revsum:"+revsum+" revenue:"+revenue+" bank:"+bank+" lastdate:"+lastdate+" strDate:"+strDate+" rowNum:"+rowNum;
    }
   
}
