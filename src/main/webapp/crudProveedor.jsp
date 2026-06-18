<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<script src="js/bootstrap.js" type="text/javascript"></script>
<script src="js/bootstrap.bundle.js" type="text/javascript"></script>
<script src="js/bootstrap.esm.js" type="text/javascript"></script>
<script src="js/jquery-4.0.0.min.js" type="text/javascript"></script>
<script src="js/datatables.js" type="text/javascript"></script>
<script src="js/sweetalert2@11.js" type="text/javascript"></script>
  
<link href="css/bootstrap.css" rel="stylesheet">
<link href="css/bootstrap-grid.css" rel="stylesheet">
<link href="css/bootstrap-reboot.css" rel="stylesheet">
<link href="css/bootstrap-utilities.css" rel="stylesheet">
<link href="css/datatables.css" rel="stylesheet">

</head>
<body>

<div class="container">
    <h1>Matenimiento de Proveedor (CRUD)</h1>
    <div class="row" style="margin-top: 4%;">
    	<div class="col-6">
    		<label for="razonsocial">Razón Social</label> 
			<input type="text" class="form-control" id="razonsocial" name="razonsocial" placeholder="Ingrese la razón social" maxlength="100" >
    	</div>	
    </div>
    <div class="row" style="margin-top: 2%">
    	<div class="col-3"></div>
    	<div class="col-3">
    		<button class="btn btn-primary" type="button" id="btnFiltrar" style="width: 200px">Filtrar</button>
    	</div>
    	<div class="col-3">
    		<button class="btn btn-primary" type="button" style="width: 200px" onclick="abrirModal()">Registra</button>
    	</div>	
	</div>
	<div class="row" style="margin-top: 4%;">
		<div class="col-12">
			<table class="table table-striped" id="id_table">
				<thead>
					<tr>
						<th>Código</th>
						<th>Razón Social</th>
						<th>RUC</th>
						<th>Dirección</th>
						<th>Correo</th>
						<th>Gerente</th>
						<th>Fecha Creación</th>
						<th>Estado</th>
						<th></th>
						<th></th>
						<th></th>
					</tr>
				</thead>
			</table>
		</div>
	</div>    
</div>

<div class="modal fade" id="id_div_modal_registra" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">Registro de Proveedor</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal"  aria-label="Cerrar"></button>
            </div>
            <div class="modal-body">
                <form id="id_form_registra">
                    <input type="hidden" name="metodo" value="REGISTRA">
                    <div class="row mb-3">
                        <label class="col-md-3 col-form-label">Razón Social</label>
                        <div class="col-md-9">
                            <input class="form-control" name="razonsocial" placeholder= "Ingrese la razón social" type="text"maxlength="100">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label class="col-md-3 col-form-label">RUC</label>
                        <div class="col-md-9">
                            <input class="form-control" name="ruc" placeholder="Ingrese el RUC" type="text" maxlength="11">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label class="col-md-3 col-form-label">Dirección</label>
                        <div class="col-md-9">
                            <input class="form-control" name="direccion" placeholder="Ingrese la dirección" type="text">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label class="col-md-3 col-form-label">Correo</label>
                        <div class="col-md-9">
                            <input class="form-control" name="correo"  placeholder="Ingrese el correo" type="email">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label class="col-md-3 col-form-label">Gerente</label>
                        <div class="col-md-9">
                            <input class="form-control" name="gerente" placeholder="Ingrese el gerente" type="text">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label class="col-md-3 col-form-label">Fecha Creación</label>
                        <div class="col-md-9">
                            <input class="form-control" name="fechaCreacion" type="date">
                        </div>
                    </div>
                    <div class="text-center">
                        <button type="button" id="id_btn_registra"  class="btn btn-primary me-2">Registrar</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<div class="modal fade" id="id_div_modal_actualiza" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">

            <div class="modal-header">
                <h5 class="modal-title">Actualiza Proveedor</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
            </div>

            <div class="modal-body">
                <form id="id_form_actualiza">
                    <input type="hidden" name="metodo" value="ACTUALIZA">
                    <input type="hidden" name="id" id="id">

                    <div class="row mb-3">
                        <label class="col-md-3 col-form-label">Razón Social</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_act_razonsocial" name="razonsocial" type="text">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label class="col-md-3 col-form-label">RUC</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_act_ruc" name="ruc" type="text" maxlength="11">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label class="col-md-3 col-form-label">Dirección</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_act_direccion" name="direccion" type="text">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label class="col-md-3 col-form-label">Correo</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_act_correo" name="correo" type="email">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label class="col-md-3 col-form-label">Gerente</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_act_gerente" name="gerente" type="text">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label class="col-md-3 col-form-label">Fecha Creación</label>
                        <div class="col-md-9">
                            <input class="form-control" id="id_act_fechaCreacion" name="fechaCreacion" type="date">
                        </div>
                    </div>
                    <div class="row mb-3">
                        <label for="id_act_estado" class="col-md-3 col-form-label">Estado</label>
                        <div class="col-md-9">
                            <select class="form-select" id="id_act_estado" name="estado">
                            	<option value="">[Seleccione]</option>
                                <option value="1">Activo</option>
                                <option value="0">Inactivo</option>
                            </select>
                        </div>
                    </div>
                    <div class="text-center">
                        <button type="button" id="id_btn_actualiza" class="btn btn-primary me-2"> Actualizar </button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<script type="text/javascript">
	$('#id_table').DataTable();

	$("#btnFiltrar").click(function (e) {
		console.log("click en filtrar");
		e.preventDefault();
	
		let razonsocial = $('#razonsocial').val();
		console.log("razonsocial: " + razonsocial);
		
		$.ajax({
			url: 'crudProveedor',
			type: 'GET',
			data: {
				filtro: razonsocial,
				metodo: "LISTA"
			},
			success: function (response) {
				console.log(response);
				agregarGrilla(response);
			}
		});
	});	

	function agregarGrilla(lista){
	 	$('#id_table').DataTable().clear();
	 	$('#id_table').DataTable().destroy();
 		$('#id_table').DataTable({
			data: lista,
			language: IDIOMA,
			columns:[
				{data: "idProveedor"},
				{data: "razonSocial"},
				{data: "ruc"},
				{data: "direccion"},
				{data: "correo"},
				{data: "gerente"},
				{data: "fechaCreacionStr"},
				{data: function(row, type, val, meta){
					return row.estado == 1 ? "Activo" : "Inactivo";  
				},className:'text-center'},
				{data: function(row, type, val, meta){
					return '<button type="button" class="btn btn-info btn-sm" onClick="verFormularioActualiza(\'' + meta.row +'\');">Editar</button>';  
				},className:'text-center'},
				{data: function(row, type, val, meta){
					return '<button type="button" class="btn btn-warning btn-sm" onClick="eliminacionLogica(\'' + row.idProveedor +'\');" >E.Lógica</button>';
				},className:'text-center'},
				{data: function(row, type, val, meta){
					return '<button type="button" class="btn btn-danger btn-sm"  onClick="eliminacionFisica(\'' + row.idProveedor +'\');" >E.Física</button>';
				},className:'text-center'},
			]                                     
	    });
}
	
	var IDIOMA = {
			processing:"procesando...",
		    lengthMenu: "_MENU_ Registros por p&aacute;gina",
		    zeroRecords: "No existen registros",
		    info: "P&aacute;gina _PAGE_ de _PAGES_",
		    infoEmpty: "Sin registros",
		    infoFiltered: "(Filtro de _MAX_ registros)",
		    search: "Buscar:",
		    paginate: {
		        "first":      "Primero",
		        "last":       "Last",
		        "next":       "Siguiente",
		        "previous":   "Anterior"
		    }
		};

	function eliminacionLogica(idProveedor){
		console.log("eliminacionLogica ==> ", idProveedor);
		 $.ajax({
	          type: "POST",
	          url: "crudProveedor", 
	          data: {"metodo":"ELIMINACION_LOGICA", "id":idProveedor},
	          success: function(data){
	        	  console.log("data ==> ", data.datos);
	        	  agregarGrilla(data.datos);
	          },
	          error: function(){
	        	  Swal.fire({title: 'Error',text: "Error al porcesar", icon: 'error'});
	          }
	    });
	}

	function eliminacionFisica(idProveedor){
	 	Swal.fire({
	        title: '¿Está seguro?',
	        text: 'El proveedor será eliminado permanentemente.',
	        icon: 'warning',
	        showCancelButton: true,
	        confirmButtonText: 'Sí, eliminar',
	        cancelButtonText: 'Cancelar'
	    }).then((result) => {
	        if (result.isConfirmed) {
		        	$.ajax({
		  	          type: "POST",
		  	          url: "crudProveedor", 
		  	          data: {"metodo": "ELIMINACION_FISICA", "id":idProveedor},
		  	          success: function(data){
		  	        	agregarGrilla(data.datos);
		  	        	Swal.fire({title: 'Mensaje',text: data.mensaje, icon: 'success' });
		  	          },
		  	          error: function(){
		  	        	Swal.fire({title: 'Error',text: "Error al porcesar", icon: 'error'});
		  	          }
		  	        });
	        }

	    });
}  
	        
function abrirModal() {
    const modal = new bootstrap.Modal( $('#id_div_modal_registra') );
    modal.show();
}	        
	        
$("#id_btn_registra").click(function(){
        $.ajax({
	          type: "POST",
	          url: "crudProveedor", 
	          data: $('#id_form_registra').serialize(),
	          success: function(data){
	        	  Swal.fire({title: 'Mensaje',text: data.mensaje, icon: 'success' });
		        	  agregarGrilla(data.datos);
	        	  const modal = bootstrap.Modal.getInstance(  $('#id_div_modal_registra') );
		        	  modal.hide();
		        	  $("#id_form_registra")[0].reset();
	          },
	          error: function(){
	        	  Swal.fire({title: 'Error',text: "Error al porcesar", icon: 'error'});
	          }
        });
});	

function verFormularioActualiza(indiceGrilla){
	// Obtener la fila seleccionada
    const proveedor = $('#id_table').DataTable().row(indiceGrilla).data();
	console.log(proveedor);
	
    // Cargar datos en el formulario
    $("#id").val(proveedor.idProveedor);
    $("#id_act_razonsocial").val(proveedor.razonSocial);
    $("#id_act_ruc").val(proveedor.ruc);
    $("#id_act_direccion").val(proveedor.direccion);
    $("#id_act_correo").val(proveedor.correo);
    $("#id_act_gerente").val(proveedor.gerente);
    $("#id_act_fechaCreacion").val(proveedor.fechaCreacionStr);
    $("#id_act_estado").val(proveedor.estado);
    
    const modal = new bootstrap.Modal( $('#id_div_modal_actualiza') );
    modal.show();
    
}

$("#id_btn_actualiza").click(function(){
    $.ajax({
          type: "POST",
          url: "crudProveedor", 
          data: $('#id_form_actualiza').serialize(),
          success: function(data){
        	  Swal.fire({title: 'Mensaje',text: data.mensaje, icon: 'success' });
	          agregarGrilla(data.datos);
        	  const modal = bootstrap.Modal.getInstance(  $('#id_div_modal_actualiza') );
	          modal.hide();
	          $("#id_form_actualiza")[0].reset();
          },
          error: function(){
        	  Swal.fire({title: 'Error',text: "Error al porcesar", icon: 'error'});
          }
    });
});	
</script>



</body>
</html>

