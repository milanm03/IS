package Entities;




import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.TableGenerator;

@Entity
@Table(name="provala")

	
public class Provala {
	@TableGenerator(name = "provala_gen", table = "id_gen", pkColumnName = "gen_name", valueColumnName = "gen_val", allocationSize = 1, pkColumnValue = "provala_gen")
	@Id
	@GeneratedValue(strategy=GenerationType.TABLE,generator="provala_gen")
	@Column(name = "idprovala", updatable = false, nullable = false)
	private int idprovala;
	@OneToOne
	@JoinColumn(name="objekatId")
	private Objekat objekat;
	@Column(name="VremeProvale")
	private String datumProvale;
	@Column(name="OpisProvale")
	private String Opis;
	
	public Provala() {}
	
	public Provala(Objekat Obj,String vremeProvale,String opis)
	{
	
		this.objekat=Obj;
		this.datumProvale=vremeProvale;
		this.Opis=opis;
	}
	public int GetIdProvale()
	{
		return idprovala;
	}
	public void SetIdProvale(int id)
	{
		this.idprovala=id;
	}
	public Objekat getObjekat()
	{
		return objekat;
	}
	public void setObjekat(Objekat obj)
	{
		this.objekat=obj;
	}
	public String getDatumProvale()
	{
		return datumProvale;
	}
	public void SetDatumProvale(String datum)
	{
		this.datumProvale=datum;
	}
	
	public String getOpisProvale()
	{
		return Opis;
	}
	public void SetOpisProvale(String Opis)
	{
		this.Opis=Opis;
	}
}
