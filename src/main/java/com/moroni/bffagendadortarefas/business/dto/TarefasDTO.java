package com.moroni.bffagendadortarefas.business.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Tarefa agendada. As datas usam o formato dd-MM-yyyy HH:mm:ss.")
public class TarefasDTO {
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private String id;
    @Schema(example = "Reunião de alinhamento")
    private String nomeTarefa;
    @Schema(example = "Revisar o planejamento da sprint")
    private String descricao;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @Schema(type = "string", example = "07-12-2026 09:00:00", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime dataCriacao;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @Schema(type = "string", example = "10-01-2027 09:00:00")
    private LocalDateTime dataEvento;
    @Schema(description = "Preenchido pelo serviço a partir do JWT", accessMode = Schema.AccessMode.READ_ONLY)
    private String emailUsuario;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    @Schema(type = "string", example = "08-12-2026 10:30:00", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime dataAlteracao;
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private StatusNotificacaoEnum statusNotificacaoEnum;
}
