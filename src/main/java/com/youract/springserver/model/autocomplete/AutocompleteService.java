package com.youract.springserver.model.autocomplete;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.StringReader;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Service
public class AutocompleteService {

    private final ObjectMapper objectMapper;

    public AutocompleteService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }


    public List<String> getAllProducts(int pageSize) {
        List<String> keywordsList = new ArrayList<>();

        try {
            HttpClient httpClient = HttpClients.createDefault();

            String apiUrl = "https://world.openfoodfacts.org/cgi/search.pl?action=process&tagtype_0=categories&tag_contains_0=contains&page_size=" + pageSize + "&json=true";
            HttpGet request = new HttpGet(apiUrl);
            HttpResponse response = httpClient.execute(request);
            String responseBody = EntityUtils.toString(response.getEntity());
            JsonNode jsonNode = objectMapper.readTree(responseBody);
            JsonNode productsNode = jsonNode.get("products");

            if (productsNode.isArray()) {
                for (JsonNode productNode : productsNode) {
                    JsonNode keywordsNode = productNode.get("_keywords");
                    if (keywordsNode != null && keywordsNode.isArray()) {
                        for (JsonNode keywordNode : keywordsNode) {
                            keywordsList.add(keywordNode.asText());
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return keywordsList;
    }




}
