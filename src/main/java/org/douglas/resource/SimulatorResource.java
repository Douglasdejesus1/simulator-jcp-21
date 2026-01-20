package org.douglas.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.douglas.model.*;
import org.douglas.service.QuestionService;
import org.douglas.service.SimulatorService;

import java.util.List;
import java.util.Map;

@Path("/api/simulator")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SimulatorResource {

    @Inject
    SimulatorService simulatorService;

    @Inject
    QuestionService questionService;

    @POST
    @Path("/create")
    public Response createSimulator(SimulatorRequest request) {
        try {
            SimulatorResponse response = simulatorService.createSimulator(request);
            return Response.ok(response).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse(e.getMessage()))
                    .build();
        }
    }

    @POST
    @Path("/submit")
    public Response submitAnswers(AnswerRequest request) {
        try {
            ResultResponse result = simulatorService.submitAnswers(request);
            return Response.ok(result).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse(e.getMessage()))
                    .build();
        }
    }

    @GET
    @Path("/{simulatorId}/questions")
    public Response getSimulatorQuestions(@PathParam("simulatorId") String simulatorId) {
        try {
            List<Question> questions = simulatorService.getSimulatorQuestions(simulatorId);
            return Response.ok(questions).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorResponse(e.getMessage()))
                    .build();
        }
    }

    @DELETE
    @Path("/{simulatorId}")
    public Response deleteSimulator(@PathParam("simulatorId") String simulatorId) {
        simulatorService.deleteSimulator(simulatorId);
        return Response.ok(new MessageResponse("Simulado deletado com sucesso")).build();
    }

    @GET
    @Path("/categories")
    public Response getCategories() {
        List<String> categories = List.of("Java", "Algoritmos", "Banco de Dados");
        return Response.ok(categories).build();
    }

    @GET
    @Path("/difficulties")
    public Response getDifficulties() {
        // Retorna os 5 níveis de dificuldade
        List<Map<String, Object>> difficulties = List.of(
            Map.of("level", 1, "description", "Nível 1 - Muito Fácil"),
            Map.of("level", 2, "description", "Nível 2 - Fácil"),
            Map.of("level", 3, "description", "Nível 3 - Médio"),
            Map.of("level", 4, "description", "Nível 4 - Difícil"),
            Map.of("level", 5, "description", "Nível 5 - Muito Difícil (Padrão)")
        );
        return Response.ok(difficulties).build();
    }

    @GET
    @Path("/questions/all")
    public Response getAllQuestions() {
        List<Question> questions = questionService.getAllQuestions();
        return Response.ok(questions).build();
    }

    @POST
    @Path("/questions/add")
    public Response addQuestion(Question question) {
        questionService.addQuestion(question);
        return Response.status(Response.Status.CREATED)
                .entity(new MessageResponse("Questão adicionada com sucesso"))
                .build();
    }

    // Classes auxiliares para respostas
    public static class ErrorResponse {
        private String error;

        public ErrorResponse(String error) {
            this.error = error;
        }

        public String getError() {
            return error;
        }

        public void setError(String error) {
            this.error = error;
        }
    }

    public static class MessageResponse {
        private String message;

        public MessageResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
