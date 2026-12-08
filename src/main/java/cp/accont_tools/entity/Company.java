package cp.accont_tools.entity;

import java.io.Serializable;
import java.util.Collection;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 *
 * @author u.dilbazi
 */
@Entity
@Table(name = "companies")
@NamedQueries({
    @NamedQuery(name = "Company.findAll", query = "SELECT c FROM Company c"),
    @NamedQuery(name = "Company.findByShortname", query = "SELECT c FROM Company c WHERE c.shortname=:shortname"),
    @NamedQuery(name = "Company.findByLoga", query = "SELECT c FROM Company c WHERE c.loga=true"),
    @NamedQuery(name = "Company.findByNotLoga", query = "SELECT c FROM Company c WHERE c.loga=false OR c.loga is null"),
    @NamedQuery(name = "Company.findByLogb", query = "SELECT c FROM Company c WHERE c.logb=true")
})
@NamedNativeQueries({
	@NamedNativeQuery(name = "Company.updateAccount", query = "UPDATE companies SET companies.account=:account WHERE companies.id=:id")
})

public class Company implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "account")
    private String account;
    @Lob
    @Column(name = "address")
    private String address;
    @Lob
    @Column(name = "bank")
    private String bank;
    @Column(name = "bik")
    private String bik;
    @Column(name = "chief")
    private String chief;
    @Column(name = "comptype")
    private Integer comptype;
    @Column(name = "contakt")
    private String contakt;
    @Column(name = "contract")
    private String contract;
    @Column(name = "descr")
    private String descr;
    @Column(name = "email")
    private String email;
    @Column(name = "fullname")
    private String fullname;
    @Column(name = "inn")
    private String inn;
    @Column(name = "person")
    private String person;
    @Column(name = "phone")
    private String phone;
    @Column(name = "pindex")
    private String pindex;
    @Column(name = "shortname")
    private String shortname;
    @Column(name = "korr")
    private String korr;
    private Integer changid;
    @Column(name = "loga")
    private Boolean loga;
    @Column(name = "logb")
    private Boolean logb;
    @Column(name = "logc")
    private Boolean logc;
    
    @OneToMany(mappedBy = "compid")
    private Collection<Doccontent> contentCollection;
    @OneToMany(mappedBy = "carrierid")
    private Collection<Realization> realCollection;
    @OneToMany(mappedBy = "compid")
    private Collection<Sberturn> sberturnCollection;
    

    public Company() {
    }
    
    

    public Company(String fullname) {
		this.fullname = fullname;
	}



	public Company(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getBik() {
        return bik;
    }

    public void setBik(String bik) {
        this.bik = bik;
    }

    public String getChief() {
        return chief;
    }

    public void setChief(String chief) {
        this.chief = chief;
    }

    public Integer getComptype() {
        return comptype;
    }

    public void setComptype(Integer comptype) {
        this.comptype = comptype;
    }

    public String getContakt() {
        return contakt;
    }

    public void setContakt(String contakt) {
        this.contakt = contakt;
    }

    public String getContract() {
        return contract;
    }

    public void setContract(String contract) {
        this.contract = contract;
    }

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getInn() {
        return inn;
    }

    public void setInn(String inn) {
        this.inn = inn;
    }

    public String getPerson() {
        return person;
    }

    public void setPerson(String person) {
        this.person = person;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPindex() {
        return pindex;
    }

    public void setPindex(String pindex) {
        this.pindex = pindex;
    }

    public String getShortname() {
        return shortname;
    }

    public void setShortname(String shortname) {
        this.shortname = shortname;
    }

    public String getKorr() {
        return korr;
    }

    public void setKorr(String korr) {
        this.korr = korr;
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

    public Integer getChangid() {
		return changid;
	}

	public void setChangid(Integer changid) {
		this.changid = changid;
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
        if (!(object instanceof Company)) {
            return false;
        }
        Company other = (Company) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Company[ id=" + id + " ]";
    }
    
}
