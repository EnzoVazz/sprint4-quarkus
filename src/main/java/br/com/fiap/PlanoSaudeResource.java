package br.com.fiap;

import br.com.fiap.beans.PlanoSaude;
import br.com.fiap.bo.PlanoSaudeBO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.Provider;

import java.sql.SQLException;
import java.util.ArrayList;

@Provider
@Path("/planosaude")
public class PlanoSaudeResource {
    private PlanoSaudeBO planoSaudeBO = new PlanoSaudeBO();

    //Selecionar
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<PlanoSaude>selecionarRs() throws SQLException, ClassNotFoundException {
        return (ArrayList<PlanoSaude>) planoSaudeBO.selecionarBo();
    }

    //Inserir
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response inserirRs(PlanoSaude planoSaude, @Context UriInfo uriInfo) throws SQLException, ClassNotFoundException {
        planoSaudeBO.inserirBo(planoSaude);
        UriBuilder builder = uriInfo.getAbsolutePathBuilder();
        builder.path(Integer.toString(planoSaude.getNumeroCarteirinha()));
        return Response.created((builder.build())).build();
    }

    //Atualizar
    @PUT
    @Path("/{numeroCarteirinha}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizarRs(@PathParam("numeroCarteirinha")int numeroCarterinhaUrl, PlanoSaude planoSaudeJson) throws SQLException, ClassNotFoundException {
        planoSaudeJson.setNumeroCarteirinha(numeroCarterinhaUrl);
        planoSaudeBO.atualizarBo(planoSaudeJson);
        return Response.ok().build();
    }

    //Deletar
    @DELETE
    @Path("/{numeroCarteirinha}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response deletarRs(@PathParam("numeroCarteirinha")int numeroCarteirinha) throws SQLException, ClassNotFoundException {
        planoSaudeBO.deletarBo(numeroCarteirinha);
        return Response.ok().build();
    }

}
