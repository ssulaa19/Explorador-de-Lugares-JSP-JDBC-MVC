package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Categoria;
import model.Lugar;
import model.Provincia;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import conexion.Conexion;
import dao.DAOFavorito;
import dao.DAOFiltros;
import dao.DAOPrincipal;


/**
 * Servlet implementation class Controller
 */
@WebServlet("/Controller")
public class Controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static boolean mostrarFav = false;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Controller() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Connection con = null;
		
		con = (Connection)session.getAttribute("con");
		if (con== null) {
			con = Conexion.conecta();
			session.setAttribute("con", con);
		}
		
		List<Provincia> listaProvincias;
		List<Categoria> listaCategorias;
		List<Lugar> listaLugares;
				
		String op = request.getParameter("op");
		switch (op) {
			case "inicio": 
				// a trabajarrrrr y obtener los datos necesarios para esta opcion
				
				// Entregamos a la vista home estos datos en forma de objeto bajo el nombre key
				// Cuidado con la key!!. En la home habra que utilizarla y llamarla IGUAL IGUAL...
				
				listaProvincias= new DAOPrincipal().getProvincias(con);
				listaCategorias = new DAOPrincipal().getCategorias(con);
				listaLugares = new DAOPrincipal().getLugares(con);
				
				session.setAttribute("provincias", listaProvincias);
				session.setAttribute("categorias", listaCategorias);
				session.setAttribute("lugares", listaLugares);
				
				mostrarFav = false;
				session.setAttribute("mostrarFav", mostrarFav);
				
				request.getRequestDispatcher("home.jsp").forward(request, response);
				break;	
				
			case "provincia":
				
				long provinciaPulsada = Long.parseLong(request.getParameter("provinciaPulsada"));
				session.setAttribute("provinciaPulsada", provinciaPulsada);

				
				if(session.getAttribute("categoriaPulsada") != null) {
					long categoriaPulsada2 = (long) session.getAttribute("categoriaPulsada");
					listaLugares = new DAOFiltros().getLugaresFiltradosPorCategoriaProvincia(con, categoriaPulsada2, provinciaPulsada);

				} else {
					listaLugares = new DAOFiltros().getLugaresFiltradosPorProvincia(con, provinciaPulsada);
				}

				session.setAttribute("lugares", listaLugares);
				request.getRequestDispatcher("home.jsp").forward(request, response);
				
				
				break;
			
			case "categoria":
				
				long categoriaPulsada = Long.parseLong(request.getParameter("categoriaPulsada"));
				session.setAttribute("categoriaPulsada", categoriaPulsada);
				
				
				if (session.getAttribute("provinciaPulsada") !=null) {
					long provinciaPulsada2 = (long) session.getAttribute("provinciaPulsada");
					listaLugares = new DAOFiltros().getLugaresFiltradosPorCategoriaProvincia(con, categoriaPulsada, provinciaPulsada2);
				} else {
					listaLugares = new DAOFiltros().getLugaresFiltradosPorCategoria(con, categoriaPulsada);
				}

				
				session.setAttribute("lugares", listaLugares);
				request.getRequestDispatcher("home.jsp").forward(request, response);
				
				break;
				
			case "fav":
				
				mostrarFav = !mostrarFav;
				session.setAttribute("mostrarFav", mostrarFav);
				
				if(mostrarFav) {
					listaLugares = new DAOFiltros().getLugaresFiltradosPorFavorito(con);
					session.setAttribute("lugares", listaLugares);
				} else {
					listaLugares = new DAOPrincipal().getLugares(con);
					session.setAttribute("lugares", listaLugares);
				}
				
				
				request.getRequestDispatcher("home.jsp").forward(request, response);
				
				break;
				
			case "agregarFav":
				
				long provinciaID = Long.parseLong(request.getParameter("lugarID"));
				
				new DAOFavorito().agregarLugarFavorito(con, provinciaID);
				listaLugares = new DAOPrincipal().getLugares(con);
				session.setAttribute("lugares", listaLugares);
				
				request.getRequestDispatcher("home.jsp").forward(request, response);
				break;
				
				
			case "quitarFav" :
				
				long provinciaIDQuitarFav = Long.parseLong(request.getParameter("lugarID"));
				
				new DAOFavorito().quitarLugarFavorito(con, provinciaIDQuitarFav);
				listaLugares = new DAOPrincipal().getLugares(con);
				session.setAttribute("lugares", listaLugares);
				
				request.getRequestDispatcher("home.jsp").forward(request, response);
				break;
				
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
