package tn.esprit.tic.ssa.autoloc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tn.esprit.tic.ssa.autoloc.controller.ClientRestController;
import tn.esprit.tic.ssa.autoloc.exception.GlobalExceptionHandler;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class AutolocApplicationTests {

    @Autowired
    private ClientRestController clientRestController;

    @Autowired
    private GlobalExceptionHandler globalExceptionHandler;

    @Test
    void contextLoads() {
        assertThat(clientRestController).isNotNull();
        assertThat(globalExceptionHandler).isNotNull();
    }
}
