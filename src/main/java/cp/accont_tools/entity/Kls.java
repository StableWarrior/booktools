package cp.accont_tools.entity;

import java.io.Serializable;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name = "kls")
@NamedQueries({
	@NamedQuery(name = "Kls.findAll", query = "SELECT k FROM Kls k"),
	@NamedQuery(name = "Kls.findByident", query = "SELECT k FROM Kls k WHERE k.ident=:ident"),
	@NamedQuery(name = "Kls.findByidentSort", query = "SELECT k FROM Kls k WHERE k.ident=:ident ORDER BY k.intvalue"),
	@NamedQuery(name = "Kls.findByIntvalue", query = "SELECT k FROM Kls k WHERE k.intvalue=:intvalue AND k.ident=:ident"),
	@NamedQuery(name = "Kls.findByValue", query = "SELECT k FROM Kls k WHERE k.value=:value AND k.ident=:ident"),
	@NamedQuery(name = "Kls.findByIntvalueGroup", query = "SELECT k.intvalue FROM Kls k WHERE  k.ident=:ident GROUP BY k.intvalue")
})

@NamedNativeQueries({
	
})
public class Kls implements Serializable{

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    
    @Column(name = "id")
    private Integer id;
    @Column(name = "name")
    private String name;
    @Column(name = "ident")
    private String ident;    
    private String value;
    private Integer intvalue;
    private Integer intvalue1;
    private Double procent;
    @Lob
    @Column(name = "descr")
    private String descr;
    @Column(name = "loga")
    private Boolean loga;
    @Column(name = "logb")
    private Boolean logb;
    @Column(name = "logc")
    private Boolean logc;
    
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getIdent() {
		return ident;
	}
	public void setIdent(String ident) {
		this.ident = ident;
	}
	
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}
	public Double getProcent() {
		return procent;
	}
	public void setProcent(Double procent) {
		this.procent = procent;
	}
	
	public Integer getIntvalue() {
		return intvalue;
	}
	public void setIntvalue(Integer intvalue) {
		this.intvalue = intvalue;
	}
	
	public Integer getIntvalue1() {
		return intvalue1;
	}
	public void setIntvalue1(Integer intvalue1) {
		this.intvalue1 = intvalue1;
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
    

}
