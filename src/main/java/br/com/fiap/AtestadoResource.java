package br.com.fiap;

import br.com.fiap.beans.Atestado;
import br.com.fiap.bo.AtestadoBO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.Provider;

import java.sql.SQLException;
import java.util.ArrayList;

@Provider
@Path("/atestado")
public class AtestadoResource {
    private AtestadoBO atestadoBO = new AtestadoBO();

    //Selecionar
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Atestado>selecionarRs() throws SQLException, ClassNotFoundException {
        return (ArrayList<Atestado>) atestadoBO.selecionarBo();
    }

    //Inserir
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response inserirRs(Atestado atestado, @Context UriInfo uriInfo) throws SQLException, ClassNotFoundException {
        atestadoBO.inserirBo(atestado);
        UriBuilder builder = uriInfo.getAbsolutePathBuilder();
        builder.path(Integer.toString(atestado.getIdAtestado()));
        return Response.created(builder.build()).build();
    }

    //Atualizar
    @PUT
    @Path("/{idAtestado}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizarRs(@PathParam("idAtestado")int idAtestadoUrl, Atestado atestadoJson) throws SQLException, ClassNotFoundException {
        atestadoJson.setIdAtestado(idAtestadoUrl);
        atestadoBO.atualizarBo(atestadoJson);
        return Response.ok().build();
    }

    //Deletar
    @DELETE
    @Path("/{idAtestado}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response deletarRs(@PathParam("idAtestado")int idAtestado) throws SQLException, ClassNotFoundException {
        atestadoBO.deletarBo(idAtestado);
        return Response.ok().build();
    }
}
