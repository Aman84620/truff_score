package com.Ankit.Score.Score;

import com.Ankit.Score.Score.Service.IRAGService;
import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class ScoreApplicationTests {

	@Autowired
	private IRAGService service;

	@Autowired
	private VectorStore vectorStore;

	@Test
	void testPdfDataLoader() {
		List<Document> documents=this.service.loadPdf();
		List<Document> transform = this.service.transform(documents);
		this.vectorStore.add(transform);
		System.out.println("Done!!!");

	}
}
