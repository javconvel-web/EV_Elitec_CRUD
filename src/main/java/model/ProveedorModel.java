package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import entidad.Proveedor;
import util.MySqlDBConexion;

public class ProveedorModel {

	public int  registraProveedor(Proveedor proveedor) {
		int salida = -1;
		Connection cn = null;
		PreparedStatement ps = null;
		try {
			//1 Crear la conexion a la BD
			cn = MySqlDBConexion.getConexion();
			
			//2 Crear el SQL de insercion
			String sql = "INSERT INTO proveedor (razonsocial, ruc, direccion, correo, gerente, fechaCreacion, estado) VALUES (?,?,?,?,?,?,1)";
			
			//3 Crear el PreparedStatement
			ps = cn.prepareStatement(sql);
			ps.setString(1, proveedor.getRazonSocial());
			ps.setString(2, proveedor.getRuc());
			ps.setString(3, proveedor.getDireccion());
			ps.setString(4, proveedor.getCorreo());
			ps.setString(5, proveedor.getGerente());
			ps.setDate(6, java.sql.Date.valueOf(proveedor.getFechaCreacion()));
			
			System.out.println("SQL: " + ps);
			
			//4 Ejecutar el SQL	
			salida = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (ps != null)
					ps.close();
				if (cn != null)
					cn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return salida;
	}
	
	public List<Proveedor> filtraProveedor(String razonSocial, String ruc, String direccion, 
			String correo, String gerente, LocalDate fechaCreacion) {

		List<Proveedor> lista = new ArrayList<Proveedor>();
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			con = MySqlDBConexion.getConexion();

			String sql =
				    "SELECT idproveedor, razonsocial, ruc, direccion, correo, gerente, estado fechaCreacion FROM proveedor WHERE "
				    + "razonsocial LIKE ? AND "
				    + "ruc LIKE ? AND "
				    + "direccion LIKE ? AND "
				    + "correo LIKE ? AND "
				    + "gerente LIKE ? AND "
				    + "(? = '9999-12-31' OR fechaCreacion <= ?)";

			ps = con.prepareStatement(sql);

			ps.setString(1, "%" + razonSocial + "%");
			ps.setString(2, "%" + ruc + "%");
			ps.setString(3, "%" + direccion + "%");
			ps.setString(4, "%" + correo + "%");
			ps.setString(5, "%" + gerente + "%");
			ps.setDate(6, java.sql.Date.valueOf(fechaCreacion));
			ps.setDate(7, java.sql.Date.valueOf(fechaCreacion));
			

			System.out.println("SQL: " + ps);

			rs = ps.executeQuery();

			while (rs.next()) {
				Proveedor p = new Proveedor();
				p.setIdProveedor(rs.getInt("idproveedor"));
				p.setRazonSocial(rs.getString("razonsocial"));
				p.setRuc(rs.getString("ruc"));
				p.setDireccion(rs.getString("direccion"));
				p.setCorreo(rs.getString("correo"));
				p.setGerente(rs.getString("gerente"));
				p.setFechaCreacion(rs.getDate("fechaCreacion").toLocalDate());
				p.setFechaCreacionStr(rs.getDate("fechaCreacion").toString());
				p.setEstado(rs.getInt("estado"));
				lista.add(p);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null) 
					rs.close();
				if (ps != null) 
					ps.close();
				if (con != null) 
					con.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}

		return lista;
	}
	
	public int eliminaProveedor(int idProveedor) {
		int salida = -1;
		Connection cn = null;
		PreparedStatement ps = null;
		try {
			// 1 Crear la conexion a la BD
			cn = MySqlDBConexion.getConexion();

			// 2 Crear el SQL de insercion
			String sql = "delete from proveedor where idproveedor = ?";

			// 3 Crear el PreparedStatement
			ps = cn.prepareStatement(sql);
			ps.setInt(1, idProveedor);

			System.out.println("SQL: " + ps);

			// 4 Ejecutar el SQL
			salida = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (ps != null)
					ps.close();
				if (cn != null)
					cn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return salida;
	}

	public int actualizaProveedor(Proveedor proveedor) {
		int salida = -1;
		Connection cn = null;
		PreparedStatement ps = null;
		try {
			// 1 Crear la conexion a la BD
			cn = MySqlDBConexion.getConexion();

			// 2 Crear el SQL de insercion
			String sql = "UPDATE proveedor set razonsocial = ?, ruc = ?, direccion = ?, correo = ?, gerente = ?, fechaCreacion = ?, estado = ? where idproveedor = ?";

			// 3 Crear el PreparedStatement
			ps = cn.prepareStatement(sql);
			ps.setString(1, proveedor.getRazonSocial());
			ps.setString(2, proveedor.getRuc());
			ps.setString(3, proveedor.getDireccion());
			ps.setString(4, proveedor.getCorreo());
			ps.setString(5, proveedor.getGerente());
			ps.setDate(6, java.sql.Date.valueOf(proveedor.getFechaCreacion()));
			ps.setInt(7, proveedor.getEstado());
			ps.setInt(8, proveedor.getIdProveedor());

			System.out.println("SQL: " + ps);

			// 4 Ejecutar el SQL
			salida = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (ps != null)
					ps.close();
				if (cn != null)
					cn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return salida;
	}

	public List<Proveedor> filtraProveedorPorNombre(String razonSocial) {

		List<Proveedor> lista = new ArrayList<Proveedor>();
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			con = MySqlDBConexion.getConexion();
			String sql = "SELECT idproveedor, razonsocial, ruc, direccion, correo, gerente, fechaCreacion, estado FROM proveedor WHERE razonsocial LIKE ? ";
			ps = con.prepareStatement(sql);
			ps.setString(1, "%" + razonSocial + "%");

			System.out.println("SQL: " + ps);

			rs = ps.executeQuery();

			while (rs.next()) {
				Proveedor a = new Proveedor();
				a.setIdProveedor(rs.getInt("idProveedor"));
				a.setRazonSocial(rs.getString("razonsocial"));
				a.setRuc(rs.getString("ruc"));
				a.setDireccion(rs.getString("direccion"));
				a.setCorreo(rs.getString("correo"));
				a.setGerente(rs.getString("gerente"));
				a.setFechaCreacion(rs.getDate("fechaCreacion").toLocalDate());
				a.setFechaCreacionStr(rs.getDate("fechaCreacion").toString());
				a.setEstado(rs.getInt("estado"));
				lista.add(a);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (ps != null)
					ps.close();
				if (con != null)
					con.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return lista;
	}
	
	public Proveedor buscarProveedor(int idProveedor) {

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Proveedor a = new Proveedor();
		try {
			con = MySqlDBConexion.getConexion();
			String sql = "SELECT idProveedor, razonsocial, ruc, direccion, correo, gerente, fechaCreacion, estado FROM proveedor WHERE idProveedor = ? ";
			ps = con.prepareStatement(sql);
			ps.setInt(1, idProveedor);

			System.out.println("SQL: " + ps);

			rs = ps.executeQuery();
			if (rs.next()) {
				a.setIdProveedor(rs.getInt("idProveedor"));
				a.setRazonSocial(rs.getString("razonsocial"));
				a.setRuc(rs.getString("ruc"));
				a.setDireccion(rs.getString("direccion"));
				a.setCorreo(rs.getString("correo"));
				a.setGerente(rs.getString("gerente"));
				a.setFechaCreacion(rs.getDate("fechaCreacion").toLocalDate());
				a.setFechaCreacionStr(rs.getDate("fechaCreacion").toString());
				a.setEstado(rs.getInt("estado"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (ps != null)
					ps.close();
				if (con != null)
					con.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return a;
	}

}
