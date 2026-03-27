package br.com.tgercontrol.infra.excecao;

import jakarta.servlet.http.HttpServletRequest;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HandlerGlobalExcecao {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResposta> tratarNaoEncontrado(RecursoNaoEncontradoException ex, HttpServletRequest request) {
        return construirResposta(HttpStatus.NOT_FOUND, ex.getMessage(), request.getRequestURI(), null);
    }

    @ExceptionHandler(ExcecaoNegocio.class)
    public ResponseEntity<ErroResposta> tratarNegocio(ExcecaoNegocio ex, HttpServletRequest request) {
        return construirResposta(HttpStatus.BAD_REQUEST, ex.getMessage(), request.getRequestURI(), null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResposta> tratarValidacao(MethodArgumentNotValidException ex, HttpServletRequest request) {
        List<String> detalhes = ex.getBindingResult().getFieldErrors().stream()
            .map(this::formatarErroCampo)
            .collect(Collectors.toList());

        return construirResposta(HttpStatus.BAD_REQUEST, "Dados inválidos", request.getRequestURI(), detalhes);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResposta> tratarGenerico(Exception ex, HttpServletRequest request) {
        return construirResposta(HttpStatus.INTERNAL_SERVER_ERROR, "Erro inesperado", request.getRequestURI(), List.of(ex.getMessage()));
    }

    private String formatarErroCampo(FieldError erro) {
        return erro.getField() + ": " + erro.getDefaultMessage();
    }

    private ResponseEntity<ErroResposta> construirResposta(HttpStatus status, String mensagem, String caminho, List<String> detalhes) {
        ErroResposta resposta = ErroResposta.builder()
            .instante(OffsetDateTime.now())
            .status(status.value())
            .erro(status.getReasonPhrase())
            .mensagem(mensagem)
            .caminho(caminho)
            .detalhes(detalhes)
            .build();
        return ResponseEntity.status(status).body(resposta);
    }
}
