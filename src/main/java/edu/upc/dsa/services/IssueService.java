package edu.upc.dsa.services;

import edu.upc.dsa.models.Issue;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import javax.inject.Singleton;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

//implementació del rest API amb singleton i DTO.

@Singleton
@Api(value = "/issue")
@Path("/issue")
@Produces(MediaType.APPLICATION_JSON)
public class IssueService {

    // les denúncies es guarden en memòria (ArrayList) amb dades dummies inicials fins que es tanca el servidor
    private final List<Issue> issues = new ArrayList<>();

    public IssueService() {
        issues.add(crearDummy("2026-12-16", "Comportament ofensiu", "Un usuari ha insultat al rànquing.", "marc"));
        issues.add(crearDummy("2026-12-17", "Error al nivell 2", "La partida s'ha tancat i ha descomptat ECTS.", "anna"));
    }

    //amb aquest get consultem la llista de denúncies
    @GET
    @ApiOperation(value = "Consulta les denúncies")
    public synchronized List<Issue> list() {
        return new ArrayList<>(issues);
    }

    //amb aquest post creem una nova denúncia
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @ApiOperation(value = "Envia una denúncia", code = 201, response = Issue.class)
    public synchronized Response add(Issue issue) {
        if (issue == null || buit(issue.getTitle()) || buit(issue.getMessage())
                || buit(issue.getDate()) || buit(issue.getSender())) {
            return Response.status(400).build();
        }
        issues.add(issue);
        return Response.status(201).entity(issue).build();
    }

    private boolean buit(String valor) {
        return valor == null || valor.trim().isEmpty();
    }

    private Issue crearDummy(String date, String title, String message, String sender) {
        Issue issue = new Issue();
        issue.setDate(date);
        issue.setTitle(title);
        issue.setMessage(message);
        issue.setSender(sender);
        return issue;
    }
}
