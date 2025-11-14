package model;

public class Categoria {
	
	private String imagen;
	private String nombre;
	private long id;
	
	public Categoria() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Categoria(String imagen, String nombre, long id) {
		super();
		this.imagen = imagen;
		this.nombre = nombre;
		this.id = id;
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
		return "Categoria [imagen=" + imagen + ", nombre=" + nombre + ", id=" + id + "]";
	}
	
	

}
