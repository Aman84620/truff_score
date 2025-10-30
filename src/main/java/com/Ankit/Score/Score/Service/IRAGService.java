package com.Ankit.Score.Score.Service;

import org.springframework.ai.document.Document;
import reactor.core.publisher.Flux;

import java.util.List;

public interface IRAGService {

    Flux<String> chat(String message);

    List<Document> loadPdf();

    List<Document> transform(List<Document> documents);


}