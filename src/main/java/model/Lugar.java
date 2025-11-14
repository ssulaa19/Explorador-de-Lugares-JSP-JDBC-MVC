package model;

public class Lugar {
	private String imagen;
	private String nombre;
	private long categoria;
	private long provincia;
	private long id;
	private long fav;

	
	public Lugar() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Lugar(long fav, String imagen, String nombre, long categoria, long provincia, long id) {
		super();
		this.fav = fav;
		this.imagen = imagen;
		this.nombre = nombre;
		this.categoria = categoria;
		this.provincia = provincia;
		this.id = id;
	}

	public long getFav() {
		return fav;
	}

	public void setFav(long fav) {
		this.fav = fav;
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

	public long getCategoria() {
		return categoria;
	}

	public void setCategoria(long categoria) {
		this.categoria = categoria;
	}

	public long getProvincia() {
		return provincia;
	}

	public void setProvincia(long provincia) {
		this.provincia = provincia;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "Lugar [fav=" + fav + ", imagen=" + imagen + ", nombre=" + nombre + ", categoria=" + categoria
				+ ", provincia=" + provincia + ", id=" + id + "]";
	}
	
	
	

}
