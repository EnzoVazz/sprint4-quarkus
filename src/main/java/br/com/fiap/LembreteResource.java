package br.com.fiap;

import br.com.fiap.beans.Lembretes;
import br.com.fiap.bo.LembretesBO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.Provider;

import java.sql.SQLException;
import java.util.ArrayList;

@Provider
@Path("/lembretes")
public class LembreteResource {
    private LembretesBO lembretesBO = new LembretesBO();

    //Selecionar
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Lembretes>selecionarRs() throws SQLException, ClassNotFoundException {
        return (ArrayList<Lembretes>) lembretesBO.selecionarBo();
    }

    //Inserir
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response inserirRs(Lembretes lembretes, @Context UriInfo uriInfo) throws SQLException, ClassNotFoundException {
        lembretesBO.inserirBo(lembretes);
        UriBuilder builder = uriInfo.getAbsolutePathBuilder();
        builder.path(Integer.toString(lembretes.getIdLembretes()));
        return Response.created(builder.build()).build();
    }

    //Atualizar
    @PUT
    @Path("/{idLembretes}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizarRs(@PathParam("idLembretes")int idLembretesUrl, Lembretes lembretesJson) throws SQLException, ClassNotFoundException {
        lembretesJson.setIdLembretes(idLembretesUrl);
        lembretesBO.atualizarBo(lembretesJson);
        return Response.ok().build();
    }

    //Deletar
    @DELETE
    @Path("/{idLembretes}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response deletarRs(@PathParam("idLembretes")int idLembretes) throws SQLException, ClassNotFoundException {
        lembretesBO.deletarBo(idLembretes);
        return Response.ok().build();
    }
}
