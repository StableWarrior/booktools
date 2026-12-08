package cp.accont_tools.entity;



import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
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
 * @author u.dilbazi
 */
@Entity
@Table(name = "ofdturn")
@NamedQueries({
    @NamedQuery(name = "Ofdturn.findAll", query = "SELECT o FROM Ofdturn o"),
    @NamedQuery(name = "Ofdturn.findByIdOne", query = "SELECT o FROM Ofdturn o WHERE o.id=:id"),
    @NamedQuery(name = "Ofdturn.findAllTrans", query = "SELECT o FROM Ofdturn o WHERE o.loga = true"),
    @NamedQuery(name = "Ofdturn.findAllTurn", query = "SELECT o FROM Ofdturn o WHERE o.logb = true"),
    @NamedQuery(name = "Ofdturn.findByDate", query = "SELECT o FROM Ofdturn o WHERE o.tdate=:tdate"),
    @NamedQuery(name = "Ofdturn.findByPeriod", query = "SELECT o FROM Ofdturn o WHERE o.tdate>=:first AND o.tdate<=:last AND o.logb = true"),
    @NamedQuery(name = "Ofdturn.findPlatformByPeriod", query = "SELECT o FROM Ofdturn o WHERE o.tdate>=:first AND o.tdate<=:last AND o.logb = true AND o.platform=:platform"),
    @NamedQuery(name = "Ofdturn.findTranByPeriod", query = "SELECT o FROM Ofdturn o WHERE o.tdate>=:first AND o.tdate<=:last AND o.loga = true ORDER BY o.tdate DESC"),
    @NamedQuery(name = "Ofdturn.findByDateTurn", query = "SELECT o FROM Ofdturn o WHERE o.tdate=:tdate AND o.logb=true"),
    @NamedQuery(name = "Ofdturn.findByDateOne", query = "SELECT o FROM Ofdturn o WHERE o.tdate=:tdate AND o.loga = true")
})
public class Ofdturn implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "klsid")
    private Integer klsid;
    @Column(name = "tdate")
    @Temporal(TemporalType.DATE)
    private Date tdate;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    private String strdate;
    @Column(name = "ofd", nullable = false)
    private Double ofd=0.0;
    @Column(name = "astral", nullable = false)
    private Double astral = 0.0;
    @Column(name = "total")
    private Double total;
    @Column(name = "platform")
    private Integer platform;
    @Column(name = "descr")
    private String descr;
    @Column(name = "loga")
    private Boolean loga;
    @Column(name = "logb")
    private Boolean logb;
    @Column(name = "logc")
    private Boolean logc;

    public Ofdturn() {
    }

    public Ofdturn(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getKlsid() {
		return klsid;
	}

	public void setKlsid(Integer klsid) {
		this.klsid = klsid;
	}

	public Date getTdate() {
        return tdate;
    }

    public String getStrdate() {
		return strdate;
	}

	public void setStrdate(String strdate) {
		this.strdate = strdate;
	}

	public void setTdate(Date tdate) {
        this.tdate = tdate;
    }

    public Double getOfd() {
        return ofd;
    }

    public void setOfd(Double ofd) {
        this.ofd = ofd;
    }

    public Double getAstral() {
        return astral;
    }

    public void setAstral(Double astral) {
        this.astral = astral;
    }

    public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public Integer getPlatform() {
		return platform;
	}

	public void setPlatform(Integer platform) {
		this.platform = platform;
	}

	public String getDescr() {
		return descr;
	}

	public void setDescr(String descr) {
		this.descr = descr;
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
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Ofdturn)) {
            return false;
        }
        Ofdturn other = (Ofdturn) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mavenproject1.Ofdturn[ id=" + id + " ]";
    }
    
}
