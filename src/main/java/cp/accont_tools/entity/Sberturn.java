package cp.accont_tools.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
@Table(name = "sberturn")
@NamedQueries({
    @NamedQuery(name = "Sberturn.findAll", query = "SELECT s FROM Sberturn s"),
    @NamedQuery(name = "Sberturn.findByPeriod", query = "SELECT s FROM Sberturn s WHERE s.first>=:first AND s.last<=:last AND s.morder+s.transfer>0.0")
    
})
public class Sberturn implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @JoinColumn(name = "compid", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.EAGER)
    private Company compid;
    @Column(name = "name")
    private String name;
    @Column(name = "first")
    @Temporal(TemporalType.DATE)
    private Date first;
    @Column(name = "last")
    @Temporal(TemporalType.DATE)
    private Date last;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "morder", columnDefinition = "Double(15,2) default '0.00'")
    private Double morder;
    @Column(name = "transfer", columnDefinition = "Double(15,2) default '0.00'")
    private Double transfer;
    @Column(name = "cprent", columnDefinition = "Double(15,2) default '0.00'")
    private Double cprent;
    @Column(name = "sberrent", columnDefinition = "Double(15,2) default '0.00'")
    private Double sberrent;
    @Column(name = "rcrent", columnDefinition = "Double(15,2) default '0.00'")
    private Double rcrent;
    @Column(name = "acquirent", columnDefinition = "Double(15,2) default '0.00'")
    private Double acquirent;
    @Column(name = "total", columnDefinition = "Double(15,2) default '0.00'")
    private Double total;
    @Column(name = "compens", columnDefinition = "Double(15,2) default '0.00'")
    private Double compens;
    @Column(name = "loga")
    private Boolean loga;
    @Column(name = "logb")
    private Boolean logb;
    @Column(name = "logc")
    private Boolean logc;

    public Sberturn() {
    }

    public Sberturn(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Company getCompid() {
        return compid;
    }

    public void setCompid(Company compid) {
        this.compid = compid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getFirst() {
        return first;
    }

    public void setFirst(Date first) {
        this.first = first;
    }

    public Date getLast() {
        return last;
    }

    public void setLast(Date last) {
        this.last = last;
    }

    public Double getMorder() {
        return morder;
    }

    public void setMorder(Double morder) {
        this.morder = morder;
    }

    public Double getTransfer() {
        return transfer;
    }

    public void setTransfer(Double transfer) {
        this.transfer = transfer;
    }

    public Double getCprent() {
        return cprent;
    }

    public void setCprent(Double cprent) {
        this.cprent = cprent;
    }

    public Double getSberrent() {
        return sberrent;
    }

    public void setSberrent(Double sberrent) {
        this.sberrent = sberrent;
    }

    public Double getRcrent() {
        return rcrent;
    }

    public void setRcrent(Double rcrent) {
        this.rcrent = rcrent;
    }

    public Double getAcquirent() {
        return acquirent;
    }

    public void setAcquirent(Double acquirent) {
        this.acquirent = acquirent;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Double getCompens() {
        return compens;
    }

    public void setCompens(Double compens) {
        this.compens = compens;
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
        if (!(object instanceof Sberturn)) {
            return false;
        }
        Sberturn other = (Sberturn) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "javaapplication9.Sberturn[ id=" + id + " ]";
    }
    
}
