package br.com.fiap;

import br.com.fiap.beans.Reagendamento;
import br.com.fiap.bo.ReagendamentoBO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.Provider;

import javax.print.attribute.standard.Media;
import java.sql.SQLException;
import java.util.ArrayList;

@Provider
@Path("/reagendamento")
public class ReagendamentoResource {
    private ReagendamentoBO reagendamentoBO = new ReagendamentoBO();

    //Selecionar
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Reagendamento>selecionarRs() throws SQLException, ClassNotFoundException {
        return (ArrayList<Reagendamento>) reagendamentoBO.selecionarBo();
    }

    //Inserir
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response inserirRs(Reagendamento reagendamento, @Context UriInfo uriInfo) throws SQLException, ClassNotFoundException {
        reagendamentoBO.inserirBo(reagendamento);
        UriBuilder builder = uriInfo.getAbsolutePathBuilder();
        builder.path(Integer.toString(reagendamento.getIdReagendamento()));
        return Response.created(builder.build()).build();
    }

    //Atualizar
    @PUT
    @Path("/{idReagendamento}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizarRs(@PathParam("idReagendamento")int idReagendamentoUrl, Reagendamento reagendamentoJson) throws SQLException, ClassNotFoundException {
        reagendamentoJson.setIdReagendamento(idReagendamentoUrl);
        reagendamentoBO.atualizarBo(reagendamentoJson);
        return Response.ok().build();
    }

    //Deletar
    @DELETE
    @Path("/{idReagendamento}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response deletarRs(@PathParam("idReagendamento")int idReagendamento) throws SQLException, ClassNotFoundException {
        reagendamentoBO.deletarBo(idReagendamento);
        return Response.ok().build();
    }
}
