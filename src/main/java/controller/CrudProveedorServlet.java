package controller;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import entidad.Proveedor;
import entidad.Respuesta;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.ProveedorModel;

@WebServlet("/crudProveedor")
public class CrudProveedorServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String metodo = req.getParameter("metodo");
		switch (metodo) {
			case "LISTA": 				{	lista(req, resp); 		} break;
			case "REGISTRA": 			{	registra(req, resp); 	} break;
			case "ACTUALIZA": 			{	actualiza(req, resp); 	} break;
			case "ELIMINACION_FISICA": 	{	eliminacionFisica(req, resp); 	} break;
			case "ELIMINACION_LOGICA": 	{	eliminacionLogica(req, resp); 	} break;
		default:
			throw new IllegalArgumentException("Unexpected value: " + metodo);
		}
	}

	private void lista(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		//1 Filtramos en la base de datos
		String filtro = req.getParameter("filtro");
		ProveedorModel model = new ProveedorModel();
		List<Proveedor> lstProveedor = model.filtraProveedorPorNombre(filtro);
		
		//2 Convertir la lista de alumnos a un formato JSON usando gson
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonSalida = gson.toJson(lstProveedor);
		System.out.println("Respuesta JSON: " + jsonSalida);
						
		//3 Enviar el JSON al JSP
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(jsonSalida);
	}

	protected void registra(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//1 Recibir los datos del formulario del JSP
		String razonsocial = req.getParameter("razonsocial");
		String ruc = req.getParameter("ruc");
		String direccion = req.getParameter("direccion");
		String correo = req.getParameter("correo");
		String gerente = req.getParameter("gerente");
		String fechaCreacion = req.getParameter("fechaCreacion");

		System.out.println("Datos recibidos: " + razonsocial + " - " + ruc + " - " + direccion + " - " + correo + " - " + gerente + " - " + fechaCreacion);
		
		//2 Se registra alumno
		Proveedor proveedor = new Proveedor();
		proveedor.setRazonSocial(razonsocial);
		proveedor.setRuc(ruc);
		proveedor.setDireccion(direccion);
		proveedor.setCorreo(correo);
		proveedor.setGerente(gerente);
		proveedor.setFechaCreacion(java.time.LocalDate.parse(fechaCreacion));
		
		
		//3 Crear un objeto ProveedorModel
		ProveedorModel model = new ProveedorModel();
		int salida = model.registraProveedor(proveedor);
		
		String mensajeSalida = (salida > 0) ? "Proveedor registrado correctamente (OK)" : "Error al registrar el proveedor";
		
		//4 Se trae todos los proveedores para actualizar la grilla
		List<Proveedor> lstProveedor = model.filtraProveedorPorNombre("%");
		
		//5 Se construye el objeto respuesta
		Respuesta objRespuesta = new Respuesta();
		objRespuesta.setMensaje(mensajeSalida);
		objRespuesta.setDatos(lstProveedor);
		
		//6 Convertir la lista de alumnos a un formato JSON usando gson
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonSalida = gson.toJson(objRespuesta);
		System.out.println("Respuesta JSON: " + jsonSalida);
				
		//7 Enviar el JSON al JSP
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(jsonSalida);
	}
	protected void actualiza(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//1 Recibir los datos del formulario del JSP
		String razonsocial = req.getParameter("razonsocial");
		String ruc = req.getParameter("ruc");
		String direccion = req.getParameter("direccion");
		String correo = req.getParameter("correo");
		String gerente = req.getParameter("gerente");
		String fechaCreacion = req.getParameter("fechaCreacion");
		String id = req.getParameter("id");
		String estado = req.getParameter("estado");
		
		System.out.println("Datos recibidos: " + id + " - " + razonsocial + " - " + ruc + " - " + direccion + " - " + correo + " - " + gerente + " - " + fechaCreacion + " - " + estado);
		
		//2 Crear un objeto Proveedor
		Proveedor proveedor = new Proveedor();
		proveedor.setIdProveedor(Integer.parseInt(id));
		proveedor.setRazonSocial(razonsocial);
		proveedor.setRuc(ruc);
		proveedor.setDireccion(direccion);
		proveedor.setCorreo(correo);
		proveedor.setGerente(gerente);
		proveedor.setFechaCreacion(java.time.LocalDate.parse(fechaCreacion));
		proveedor.setEstado(Integer.parseInt(estado));
		
		
		//3 Actualiza Proveedor
		ProveedorModel model = new ProveedorModel();
		int salida = model.actualizaProveedor(proveedor);
		String mensajeSalida = (salida > 0) ? "Proveedor actualizado correctamente (OK)" : "Error al actualizar el proveedor";
		
		//4 Se trae todos los proveedores para actualizar la grilla
		List<Proveedor> lstProveedor = model.filtraProveedorPorNombre("%");
		
		//5 Se construye el objeto respuesta
		Respuesta objRespuesta = new Respuesta();
		objRespuesta.setMensaje(mensajeSalida);
		objRespuesta.setDatos(lstProveedor);
		
		//6 Convertir la lista de proveedores a un formato JSON usando gson
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonSalida = gson.toJson(objRespuesta);
		System.out.println("Respuesta JSON: " + jsonSalida);
				
		//7 Enviar el JSON al JSP
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(jsonSalida);
	}
	
	protected void eliminacionFisica(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//1 Recibir los datos del formulario del JSP
		String id = req.getParameter("id");
		System.out.println("Datos recibidos: " + id);
		
		//2 Se elimina Proveedor
		ProveedorModel model = new ProveedorModel();
		int salida = model.eliminaProveedor(Integer.parseInt(id));
		String mensajeSalida = (salida > 0) ? "Proveedor de codigo " + id + " eliminado correctamente." : "Error al eliminar el proveedor";
		
		//4 Se trae todos los proveedores para actualizar la grilla
		List<Proveedor> lstProveedor = model.filtraProveedorPorNombre("%");
		
		//5 Se construye el objeto respuesta
		Respuesta objRespuesta = new Respuesta();
		objRespuesta.setMensaje(mensajeSalida);
		objRespuesta.setDatos(lstProveedor);
		
		//6 Convertir la lista de proveedores a un formato JSON usando gson
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonSalida = gson.toJson(objRespuesta);
		System.out.println("Respuesta JSON: " + jsonSalida);
				
		//7 Enviar el JSON al JSP
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(jsonSalida);
	}

	protected void eliminacionLogica(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//1 Recibir los datos del formulario del JSP
		String id = req.getParameter("id");
		System.out.println("Datos recibidos: " + id);
		
		//2 Se elimina Alumno
		ProveedorModel model = new ProveedorModel();
		Proveedor objProveedor = model.buscarProveedor(Integer.parseInt(id));
		if (objProveedor.getEstado() == 1) {
			objProveedor.setEstado(0);
		}else {
			objProveedor.setEstado(1);
		}
		model.actualizaProveedor(objProveedor);
		
		//4 Se trae todos los proveedores para actualizar la grilla
		List<Proveedor> lstProveedor = model.filtraProveedorPorNombre("%");
		
		//5 Se construye el objeto respuesta
		Respuesta objRespuesta = new Respuesta();
		objRespuesta.setDatos(lstProveedor);
		
		//6 Convertir la lista de proveedores a un formato JSON usando gson
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonSalida = gson.toJson(objRespuesta);
		System.out.println("Respuesta JSON: " + jsonSalida);
				
		//7 Enviar el JSON al JSP
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(jsonSalida);
	}

	
}
