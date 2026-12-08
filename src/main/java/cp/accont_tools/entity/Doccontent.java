package cp.accont_tools.entity;


import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

/**
 *
 * @author u.dilbazi
 */
@Entity
@Table(name = "doccontent")
@NamedQueries({
    @NamedQuery(name = "Doccontent.findAll", query = "SELECT d FROM Doccontent d")})
public class Doccontent implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;    
    @JoinColumn(name = "docid", referencedColumnName = "id")
    @ManyToOne
    private Doc docid;    
    @Column(name = "action")
    private Integer action;
    @Column(name = "actdate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date actdate;
    @JoinColumn(name = "compid", referencedColumnName = "id")
    @ManyToOne
    private Company compid;    
    @Column(name = "sum1")
    private Double sum1;
    @Column(name = "sum2")
    private Double sum2;
    @Column(name = "sum3")
    private Double sum3;
    @Column(name = "sum4")
    private Double sum4;
    @Column(name = "sum5")
    private Double sum5;
    @Column(name = "sum6")
    private Double sum6;
    @Column(name = "sum7")
    private Double sum7;
    @Column(name = "sum8")
    private Double sum8;
    @Column(name = "sum9")
    private Double sum9;
    @Column(name = "sum10")
    private Double sum10;    
    @Lob
    @Column(name = "descr")
    private String descr;
    @Column(name = "loga")
    private Short loga;
    @Column(name = "logb")
    private Short logb;
    @Column(name = "logc")
    private Short logc;

    public Doccontent() {
    }

    public Doccontent(Integer id) {
        this.id = id;
    }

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

    public Integer getAction() {
        return action;
    }

    public void setAction(Integer action) {
        this.action = action;
    }

    public Date getActdate() {
        return actdate;
    }

    public void setActdate(Date actdate) {
        this.actdate = actdate;
    }

    public Company getCompid() {
		return compid;
	}

	public void setCompid(Company compid) {
		this.compid = compid;
	}

	public Double getSum1() {
        return sum1;
    }

    public void setSum1(Double sum1) {
        this.sum1 = sum1;
    }

    public Double getSum2() {
        return sum2;
    }

    public void setSum2(Double sum2) {
        this.sum2 = sum2;
    }

    public Double getSum3() {
        return sum3;
    }

    public void setSum3(Double sum3) {
        this.sum3 = sum3;
    }

    public Double getSum4() {
        return sum4;
    }

    public void setSum4(Double sum4) {
        this.sum4 = sum4;
    }

    public Double getSum5() {
        return sum5;
    }

    public void setSum5(Double sum5) {
        this.sum5 = sum5;
    }

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
    }

    public Short getLoga() {
        return loga;
    }

    public void setLoga(Short loga) {
        this.loga = loga;
    }

    public Short getLogb() {
        return logb;
    }

    public void setLogb(Short logb) {
        this.logb = logb;
    }

    public Short getLogc() {
        return logc;
    }

    public void setLogc(Short logc) {
        this.logc = logc;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Doccontent)) {
            return false;
        }
        Doccontent other = (Doccontent) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "handlers.Doccontent[ id=" + id + " ]";
    }
    
}
