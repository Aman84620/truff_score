package com.Ankit.Score.Score.Service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;
import org.springframework.ai.rag.preretrieval.query.expansion.MultiQueryExpander;
import org.springframework.ai.rag.preretrieval.query.transformation.RewriteQueryTransformer;
import org.springframework.ai.rag.preretrieval.query.transformation.TranslationQueryTransformer;
import org.springframework.ai.rag.retrieval.join.ConcatenationDocumentJoiner;
import org.springframework.ai.reader.ExtractedTextFormatter;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;

@Service
public class RAGServiceImpl implements IRAGService {

    @Value("classpath:RAG_Score.pdf")
    private Resource pdfResource;

    private final ChatClient client;

    @Autowired
    private VectorStore vectorStore;

    @Autowired
    public RAGServiceImpl(ChatClient.Builder client) {
        this.client = client.build();
    }


    public Flux<String> chat(String message) {

        RetrievalAugmentationAdvisor advisor = RetrievalAugmentationAdvisor.builder()
                .queryTransformers(
                        RewriteQueryTransformer.builder()
                                .chatClientBuilder(client.mutate().clone())
                                .build(),
                        TranslationQueryTransformer.builder()
                                .chatClientBuilder(client.mutate().clone())
                                .targetLanguage("hindi")
                                .build()
                )
                .queryExpander(MultiQueryExpander.builder()
                        .chatClientBuilder(client.mutate().clone())
                        .numberOfQueries(3)
                        .build())
                .documentRetriever(
                        VectorStoreDocumentRetriever.builder()
                                .vectorStore(vectorStore)
                                .topK(3)
                                .similarityThreshold(0.3)
                                .build()
                )
                .documentJoiner(new ConcatenationDocumentJoiner())
                .queryAugmenter(ContextualQueryAugmenter.builder().build())
                .build();

        return client.prompt()
                .advisors(advisor)
                .user(message)
                .stream()
                .content();
    }


    @Override
    public List<Document> loadPdf() {
        PagePdfDocumentReader pdfReader = new PagePdfDocumentReader(pdfResource,
                PdfDocumentReaderConfig.builder()
                        .withPageBottomMargin(0)
                        .withPageExtractedTextFormatter(
                                ExtractedTextFormatter.builder()
                                        .withNumberOfBottomTextLinesToDelete(0)
                                        .build())
                        .withPagesPerDocument(1)
                        .build());

        return pdfReader.read();
    }


    @Override
    public List<Document> transform(List<Document> documents) {
        TokenTextSplitter splitter = new TokenTextSplitter(300, 500, 50, 5000, true);

        List<Document> sanitized = documents.stream()
                .map(doc -> new Document(cleanText(doc.getFormattedContent())))
                .toList();

        return splitter.transform(sanitized);
    }


    private String cleanText(String text) {
        return text.replaceAll("[^\\x00-\\x7F]", " ")
                .replaceAll("\\p{Cntrl}", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }
}
