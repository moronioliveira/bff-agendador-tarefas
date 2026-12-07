package com.moroni.bffagendadortarefas.controller;

import com.moroni.bffagendadortarefas.business.dto.StatusNotificacaoEnum;
import com.moroni.bffagendadortarefas.business.dto.TarefasDTO;
import com.moroni.bffagendadortarefas.infrastructure.client.TarefasClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Tarefas", description = "Agendamento de tarefas (encaminha para o serviço `agendador-tarefas`). Todas as rotas exigem JWT.")
public class TarefasController {

    private final TarefasClient tarefasClient;

    @PostMapping
    @Operation(summary = "Cria uma tarefa", description = "O e-mail do dono vem do JWT e o status inicial é PENDENTE.")
    public ResponseEntity<TarefasDTO> grava(@RequestBody TarefasDTO dto,
                                            @Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tarefasClient.gravaTarefa(dto, token));
    }

    @GetMapping
    @Operation(summary = "Lista as tarefas do usuário do token")
    public ResponseEntity<List<TarefasDTO>> lista(@Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tarefasClient.buscaTarefasDoUsuario(token));
    }

    @GetMapping("/eventos")
    @Operation(summary = "Lista tarefas por período",
            description = "Datas em ISO date-time, ex.: 2027-01-01T00:00:00")
    public ResponseEntity<List<TarefasDTO>> buscaPorPeriodo(
            @Parameter(example = "2027-01-01T00:00:00") @RequestParam String dataInicial,
            @Parameter(example = "2027-01-31T23:59:59") @RequestParam String dataFinal,
            @Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tarefasClient.buscaPorPeriodo(dataInicial, dataFinal, token));
    }

    @PutMapping
    @Operation(summary = "Atualiza campos de uma tarefa")
    public ResponseEntity<TarefasDTO> atualiza(@RequestBody TarefasDTO dto, @RequestParam("id") String id,
                                               @Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tarefasClient.atualiza(dto, id, token));
    }

    @PatchMapping
    @Operation(summary = "Altera o status da notificação")
    public ResponseEntity<TarefasDTO> alteraStatus(@RequestParam("status") StatusNotificacaoEnum status,
                                                   @RequestParam("id") String id,
                                                   @Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tarefasClient.alteraStatus(status, id, token));
    }

    @DeleteMapping
    @Operation(summary = "Remove uma tarefa")
    public ResponseEntity<Void> deleta(@RequestParam("id") String id,
                                       @Parameter(hidden = true) @RequestHeader("Authorization") String token) {
        tarefasClient.deleta(id, token);
        return ResponseEntity.ok().build();
    }
}
