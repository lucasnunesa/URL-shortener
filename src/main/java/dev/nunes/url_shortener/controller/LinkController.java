package dev.nunes.url_shortener.controller;

import dev.nunes.url_shortener.dto.request.ShortenUrlRequest;
import dev.nunes.url_shortener.dto.response.LinkResponse;
import dev.nunes.url_shortener.service.LinkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Slf4j
@RestController
@Tag(name = "Links", description = "Operações de encurtamento e redirecionamento de URLs")
@Validated
public class LinkController {

    @Autowired
    private LinkService linkService;

    @Operation(
            summary = "Encurta uma URL original",
            description = "Recebe uma URL válida e retorna a versão encurtada.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "URL encurtada com sucesso",
                            content = @Content(schema = @Schema(implementation = LinkResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Requisição inválida", content = @Content),
                    @ApiResponse(responseCode = "429", description = "Limite de requisições atingido", content = @Content)
            }
    )
    @PostMapping("/shorten")
    public ResponseEntity<LinkResponse> shortenUrl(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto com a URL original",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ShortenUrlRequest.class))
            )
            @RequestBody @Validated ShortenUrlRequest request) {
        log.info("Recebida solicitação para encurtar URL: {}", request.getOriginalUrl());
        LinkResponse response = linkService.shortenUrl(request.getOriginalUrl());
        log.info("URL encurtada gerada: {}", response.getShortUrl());
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Redireciona uma URL curta para a original",
            description = "Recebe o código da URL curta e redireciona para a URL original.",
            parameters = {
                    @Parameter(name = "shortUrl", description = "Código da URL curta", required = true)
            },
            responses = {
                    @ApiResponse(responseCode = "302", description = "Redirecionamento realizado"),
                    @ApiResponse(responseCode = "404", description = "URL não encontrada", content = @Content)
            }
    )
    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirectToOriginal(@PathVariable String shortUrl) {
        log.info("Solicitado redirecionamento para shortUrl: {}", shortUrl);
        String originalUrl = linkService.getOriginalUrl(shortUrl);
        log.info("Redirecionando para URL original: {}", originalUrl);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }
}
