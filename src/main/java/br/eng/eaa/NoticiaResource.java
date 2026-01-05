package br.eng.eaa;

import br.eng.eaa.model.Noticia;
import br.eng.eaa.service.NoticiaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/news")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class NoticiaResource {

    @Inject
    NoticiaService noticiaService;

    @GET
    public List<Noticia> listarTodas() {
        return noticiaService.listarTodas();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(Long id) {
        return noticiaService.buscarPorId(id)
                .map(Response:: ok)
                .orElse(Response.status(Response.Status.NOT_FOUND))
                .build();
    }

    @POST
    public Response salvar(Noticia noticia) {
        return Response.status(Response.Status.CREATED)
                .entity(noticiaService.salvar(noticia))
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, Noticia noticia) {
        if (noticiaService.buscarPorId(id).isEmpty()){
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(noticiaService.atualizar(id, noticia)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") Long id) {
        if (noticiaService.deletar(id)){
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }


}
