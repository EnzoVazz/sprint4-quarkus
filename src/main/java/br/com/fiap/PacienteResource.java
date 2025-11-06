package br.com.fiap;

import br.com.fiap.beans.Paciente;
import br.com.fiap.bo.PacienteBO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.Provider;

import java.sql.SQLException;
import java.util.ArrayList;

@Provider
@Path("/paciente")
public class PacienteResource {
    private PacienteBO pacienteBO = new PacienteBO();

    //Selecionar
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Paciente>selecionarRs() throws SQLException, ClassNotFoundException {
        return (ArrayList<Paciente>) pacienteBO.selecionarBo();
    }

    //Inserir
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response inserirRs(Paciente paciente, @Context UriInfo uriInfo) throws SQLException, ClassNotFoundException {
        pacienteBO.inserirBo(paciente);
        UriBuilder builder = uriInfo.getAbsolutePathBuilder();
        builder.path(Integer.toString(paciente.getIdPaciente()));
        return Response.created(builder.build()).build();
    }

    //Atualizar
    @PUT
    @Path("/{idPaciente}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizarRs(@PathParam("idPaciente") int idPacienteUrl, Paciente pacienteJson) throws SQLException, ClassNotFoundException {
        pacienteJson.setIdPaciente(idPacienteUrl);
        pacienteBO.atualizarBo(pacienteJson);
        return Response.ok().build();
    }

    //Deletar
    @DELETE
    @Path("/{idPaciente}")
    public Response deletarRs(@PathParam("idPaciente")int idPaciente) throws SQLException, ClassNotFoundException {
        pacienteBO.deletarBo(idPaciente);
        return Response.ok().build();
    }
}
