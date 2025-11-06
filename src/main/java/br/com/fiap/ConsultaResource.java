package br.com.fiap;

import br.com.fiap.beans.Consulta;
import br.com.fiap.bo.ConsultaBO;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.Provider;

import java.sql.SQLException;
import java.util.ArrayList;

@Provider
@Path("/consulta")
public class ConsultaResource {
    private ConsultaBO consultaBO = new ConsultaBO();

    //Selecionar
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ArrayList<Consulta>selecionarRs() throws SQLException, ClassNotFoundException {
        return (ArrayList<Consulta>) consultaBO.selecionarBo();
    }

    //Inserir
    @POST
    @Consumes (MediaType.APPLICATION_JSON)

    public Response inserirRs(Consulta consulta, @Context UriInfo uriInfo) throws SQLException, ClassNotFoundException {
        consultaBO.inserirBo(consulta);
        UriBuilder builder = uriInfo.getAbsolutePathBuilder();
        builder.path(Integer.toString(consulta.getIdConsulta()));
        return Response.created(builder.build()).build();
    }

    //Atualizar
    @PUT
    @Path("/{idConsulta}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualiarRs(@PathParam("idConsulta")int idConsultaUrl, Consulta consultaJson) throws SQLException, ClassNotFoundException {
        consultaJson.setIdConsulta(idConsultaUrl);
        consultaBO.atualizarBo(consultaJson);
        return Response.ok().build();

    }

    //Deletar
    @DELETE
    @Path("/{idConsulta}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response deletarRs(@PathParam("idConsulta")int idConsulta) throws SQLException, ClassNotFoundException {
        consultaBO.deletarBo(idConsulta);
        return Response.ok().build();
    }
}
