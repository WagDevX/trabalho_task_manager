package com.example.tarefas;

import com.example.tarefas.model.Tarefa;
import com.example.tarefas.repository.TarefaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TarefaControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private TarefaRepository tarefaRepository;

    @Test
    public void testCreateAndGetTarefa() {
        String url = "http://localhost:" + port + "/tarefas";
        Tarefa t = new Tarefa("Teste", LocalDate.now().plusDays(1), "Fulano");

        ResponseEntity<Tarefa> createResp = restTemplate.postForEntity(url, t, Tarefa.class);
        assertThat(createResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Tarefa criado = createResp.getBody();
        assertThat(criado).isNotNull();
        Long id = criado.getId();

        ResponseEntity<Tarefa> getResp = restTemplate.getForEntity(url + "/" + id, Tarefa.class);
        assertThat(getResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(getResp.getBody().getNome()).isEqualTo("Teste");

        // cleanup
        tarefaRepository.deleteById(id);
    }
}
