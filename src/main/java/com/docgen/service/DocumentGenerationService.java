package com.docgen.service;

import com.docgen.entity.Client;
import com.docgen.entity.Template;
import com.docgen.exception.ClientNotFoundException;
import com.docgen.exception.TemplateNotFoundException;
import com.docgen.repository.ClientRepository;
import com.docgen.repository.TemplateRepository;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class DocumentGenerationService {

    private final ClientRepository clientRepository;
    private final TemplateRepository templateRepository;

    public String generateDocumentHtml(UUID clientId, UUID templateId) {
        log.info("Generating document for client: {}, template: {}", clientId, templateId);
        
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ClientNotFoundException("Cliente não encontrado com id: " + clientId));

        Template template = templateRepository.findById(templateId)
                .orElseThrow(() -> new TemplateNotFoundException("Modelo de documento não encontrado com id: " + templateId));

        if (!template.getIsActive()) {
            throw new IllegalArgumentException("Template não está ativo");
        }

        String html = template.getHtmlContent();

        // Replace placeholders with client data using more robust replacement
        html = replacePlaceholder(html, "NOME_COMPLETO", client.getFullName());
        html = replacePlaceholder(html, "CPF", client.getCpf());
        html = replacePlaceholder(html, "NACIONALIDADE", client.getNationality());
        html = replacePlaceholder(html, "ESTADO_CIVIL", client.getMaritalStatus());
        
        // Handle address JSON object
        if (client.getAddress() != null) {
            html = replaceAddressPlaceholders(html, client.getAddress());
        }

        log.debug("Document generated successfully for client: {}", clientId);
        return html;
    }

    private String replacePlaceholder(String html, String placeholder, String value) {
        if (value == null) {
            value = "";
        }
        String pattern = "\\{\\{" + placeholder + "\\}\\}";
        return html.replaceAll(pattern, value);
    }

    private String replaceAddressPlaceholders(String html, JsonNode address) {
        String result = html;
        
        if (address.has("logradouro")) {
            result = replacePlaceholder(result, "ENDERECO_LOGRADOURO", address.get("logradouro").asText());
        }
        if (address.has("numero")) {
            result = replacePlaceholder(result, "ENDERECO_NUMERO", address.get("numero").asText());
        }
        if (address.has("complemento")) {
            result = replacePlaceholder(result, "ENDERECO_COMPLEMENTO", address.get("complemento").asText());
        }
        if (address.has("bairro")) {
            result = replacePlaceholder(result, "ENDERECO_BAIRRO", address.get("bairro").asText());
        }
        if (address.has("cidade")) {
            result = replacePlaceholder(result, "ENDERECO_CIDADE", address.get("cidade").asText());
        }
        if (address.has("estado")) {
            result = replacePlaceholder(result, "ENDERECO_ESTADO", address.get("estado").asText());
        }
        if (address.has("cep")) {
            result = replacePlaceholder(result, "ENDERECO_CEP", address.get("cep").asText());
        }
        
        return result;
    }
}
