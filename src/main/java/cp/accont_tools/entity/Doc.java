package cp.accont_tools.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;


@Entity
@Table(name = "doc")
@NamedQueries({
    @NamedQuery(name = "Doc.findAll", query = "SELECT d FROM Doc d")
    //@NamedQuery(name = "Doc.findAllDesc", query = "SELECT d FROM Doc d ORDER BY DESC")    
	})

public class Doc implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "docdate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date docdate;
    @Column(name = "period")
    private String period;
    @Column(name = "owner")
    private Integer owner;
    @Column(name = "type")
    private Integer type;
    @Column(name = "actdate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date actdate;
    @Column(name = "lastdate")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastdate;
    public Date getLastdate() {
		return lastdate;
	}

	public void setLastdate(Date lastdate) {
		this.lastdate = lastdate;
	}

	@Column(name = "descr")
    private String descr;
    @Column(name = "loga")
    private Short loga;
    @Column(name = "logb")
    private Short logb;
    @Column(name = "logc")
    private Short logc;
    
    @OneToMany(mappedBy = "docid", cascade = CascadeType.ALL)
    private Collection<Realization> realizationCollection;

    public Doc() {
    }

    public Doc(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getDocdate() {
        return docdate;
    }

    public void setDocdate(Date docdate) {
        this.docdate = docdate;
    }

    public String getPeriod() {
		return period;
	}

	public void setPeriod(String period) {
		this.period = period;
	}

	public Integer getOwner() {
        return owner;
    }

    public void setOwner(Integer owner) {
        this.owner = owner;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Date getActdate() {
        return actdate;
    }

    public void setActdate(Date actdate) {
        this.actdate = actdate;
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

    
	public Collection<Realization> getRealizationCollection() {
		return realizationCollection;
	}

	public void setRealizationCollection(Collection<Realization> realizationCollection) {
		this.realizationCollection = realizationCollection;
	}

	@Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Doc)) {
            return false;
        }
        Doc other = (Doc) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "handlers.Doc[ id=" + id + " ]";
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }
    
    
    
    
}
