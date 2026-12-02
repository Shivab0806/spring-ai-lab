package com.spring.ai.rag.component;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RAGComponent {

    private final VectorStore vectorStore;

    public RAGComponent(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void loadData() {
        // Load data into the vector store
        List<String> documents = retrieveData();
       java.util.List<Document> documentList =documents.stream().map(Document::new).toList();
        vectorStore.add(documentList);
    }

    public List<String> retrieveData() {

        return List.of(

                // DOCUMENT 1 - CRICKET
                """
                Cricket is one of the most popular sports in the world and is followed by millions
                of fans. The game originated in England and has evolved into multiple formats
                including Test cricket, One Day Internationals (ODIs), and Twenty20 (T20).
                Test matches are played over five days and are considered the purest form of
                the sport. The Indian Premier League (IPL) is one of the most successful
                T20 tournaments globally. Virat Kohli is regarded as one of the greatest batsmen
                in modern cricket. Sachin Tendulkar is known as the 'God of Cricket' by many fans.
                Bowling styles include fast bowling, swing bowling, seam bowling, and spin bowling.
                Cricket requires teamwork, strategy, fitness, and mental toughness.
                """,

                // DOCUMENT 2 - POLITICS
                """
                Politics is the process through which groups of people make collective decisions.
                Democratic countries allow citizens to elect representatives through elections.
                India is the world's largest democracy and follows a parliamentary system.
                The President serves as the constitutional head while the Prime Minister leads
                the government. The Parliament of India consists of the Lok Sabha and Rajya Sabha.
                Political parties play a significant role in shaping public policy and governance.
                Public administration, lawmaking, and economic planning are important aspects
                of modern political systems.
                """,

                // DOCUMENT 3 - MEDICAL
                """
                Medical science focuses on maintaining health and preventing diseases.
                The human body contains multiple organ systems including the circulatory,
                respiratory, digestive, and nervous systems. The heart pumps blood throughout
                the body while the lungs are responsible for oxygen exchange.
                Vaccination helps prevent infectious diseases by training the immune system.
                Diabetes is a chronic disease that affects blood sugar regulation.
                Regular exercise, proper nutrition, and adequate sleep contribute to overall health.
                Healthcare professionals such as doctors, nurses, and specialists work together
                to diagnose and treat patients.
                """,

                // DOCUMENT 4 - JAVA
                """
                Java is a popular object-oriented programming language developed by Sun Microsystems.
                It follows the principle of 'Write Once, Run Anywhere' through the Java Virtual Machine.
                Core concepts in Java include encapsulation, inheritance, polymorphism, and abstraction.
                Java applications are compiled into bytecode that runs on the JVM.
                Spring Boot simplifies enterprise application development by reducing configuration.
                Multithreading enables concurrent execution of tasks.
                Java is widely used in backend systems, microservices, banking applications,
                e-commerce platforms, and large-scale enterprise software.
                """,

                // DOCUMENT 5 - SPRING BOOT
                """
                Spring Boot is an opinionated framework built on top of the Spring ecosystem.
                It simplifies the creation of production-ready applications using auto-configuration.
                Developers can create REST APIs, microservices, and enterprise applications with ease.
                Embedded servers such as Tomcat allow applications to run independently without
                external deployment. Spring Boot integrates well with databases, messaging systems,
                security frameworks, and cloud platforms. Common annotations include @RestController,
                @Service, @Repository, and @Configuration.
                """,

                // DOCUMENT 6 - HISTORY
                """
                History is the study of past events and civilizations.
                Ancient civilizations such as Mesopotamia, Egypt, Greece, and Rome significantly
                influenced human development. The Industrial Revolution transformed manufacturing
                and transportation during the eighteenth and nineteenth centuries.
                World War I and World War II were among the most significant conflicts in modern history.
                The Indus Valley Civilization was one of the earliest urban societies.
                Historical research helps people understand cultural evolution and social change.
                """,

                // DOCUMENT 7 - ARTIFICIAL INTELLIGENCE
                """
                Artificial Intelligence is a branch of computer science focused on creating systems
                capable of performing tasks that typically require human intelligence.
                AI applications include speech recognition, computer vision, recommendation systems,
                autonomous vehicles, and natural language processing.
                Machine Learning is a subset of AI that enables systems to learn from data.
                Deep Learning uses neural networks with multiple layers to identify complex patterns.
                Modern AI technologies are transforming industries such as healthcare, finance,
                education, and manufacturing.
                """,

                // DOCUMENT 8 - DATABASES
                """
                Databases are systems used to store and manage information efficiently.
                Relational databases such as MySQL, PostgreSQL, and Oracle organize data into tables.
                SQL is the standard language used to query relational databases.
                Important concepts include primary keys, foreign keys, indexes, joins, and transactions.
                Database normalization helps reduce redundancy.
                Modern applications often combine relational databases with caching and search systems.
                """,

                // DOCUMENT 9 - CLOUD COMPUTING
                """
                Cloud computing provides on-demand access to computing resources over the internet.
                Major cloud providers include Amazon Web Services, Microsoft Azure, and Google Cloud.
                Cloud services are categorized into Infrastructure as a Service, Platform as a Service,
                and Software as a Service. Organizations use cloud technologies for scalability,
                reliability, disaster recovery, and cost optimization.
                Containers and Kubernetes are widely used in cloud-native environments.
                """,

                // DOCUMENT 10 - RAG
                """
                Retrieval Augmented Generation is an AI architecture that combines large language models
                with external knowledge retrieval. Instead of relying solely on model training data,
                a RAG system retrieves relevant documents from a vector database and includes them
                as context before generating responses. Typical RAG pipelines involve document ingestion,
                chunking, embedding generation, vector storage, similarity search, and response generation.
                Popular vector databases include Pinecone, Weaviate, ChromaDB, and Milvus.
                RAG helps improve factual accuracy and reduces hallucinations.
                """,

                // DOCUMENT 11 - SPACE
                """
                Space is the vast region beyond Earth's atmosphere.
                The solar system consists of the Sun and the celestial bodies that orbit it.
                Earth is the third planet from the Sun while Mars is known as the Red Planet.
                NASA successfully landed humans on the Moon during the Apollo missions.
                Space exploration has led to advancements in communication, navigation,
                and scientific research. Telescopes enable astronomers to observe distant galaxies.
                """,

                // DOCUMENT 12 - FINANCE
                """
                Finance involves the management of money, investments, and financial risks.
                Stocks represent ownership in companies while bonds represent debt obligations.
                Diversification helps investors reduce risk by spreading investments across assets.
                Inflation refers to the general increase in prices over time.
                Banks provide loans, savings accounts, and payment services.
                Financial planning is important for achieving long-term economic goals.
                """
        );
    }

}
