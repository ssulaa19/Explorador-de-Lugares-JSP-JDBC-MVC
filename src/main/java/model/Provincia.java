package model;

public class Provincia {
	
	private String folleto;
	private String imagen;
	private String nombre;
	private long id;
	
	public Provincia() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Provincia(String folleto, String imagen, String nombre, long id) {
		super();
		this.folleto = folleto;
		this.imagen = imagen;
		this.nombre = nombre;
		this.id = id;
	}

	public String getFolleto() {
		return folleto;
	}

	public void setFolleto(String folleto) {
		this.folleto = folleto;
	}

	public String getImagen() {
		return imagen;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "Provincia [folleto=" + folleto + ", imagen=" + imagen + ", nombre=" + nombre + ", id=" + id + "]";
	}
	
	

}
