package br.com.fiap;

import br.com.fiap.beans.Login;
import br.com.fiap.bo.LoginBO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.Provider;

import java.sql.SQLException;
import java.util.ArrayList;

@Provider
@Path("/login")
public class LoginResource {
    private LoginBO loginBO = new LoginBO();

    //Selecionar
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Login>selecionarRs() throws SQLException, ClassNotFoundException {
        return (ArrayList<Login>) loginBO.selecionarBo();
    }

    //Inserir
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response inserirRs(Login login, @Context UriInfo uriInfo) throws SQLException, ClassNotFoundException {
        loginBO.inserirBo(login);
        UriBuilder builder = uriInfo.getAbsolutePathBuilder();
        builder.path(Integer.toString(login.getIdUsuario()));
        return Response.created(builder.build()).build();
    }

    //Atualizar
    @PUT
    @Path("/{idUsuario}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizarRs(@PathParam("idUsuario")int idUsuarioUrl, Login loginJson) throws SQLException, ClassNotFoundException {
        loginJson.setIdUsuario(idUsuarioUrl);
        loginBO.atualizarBo(loginJson);
        return Response.ok().build();
    }

    //Deletar
    @DELETE
    @Path("/{idUsuario}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response deletarRs(@PathParam("idUsuario")int idUsuario) throws SQLException, ClassNotFoundException {
        loginBO.deletarBo(idUsuario);
        return Response.ok().build();
    }
}
