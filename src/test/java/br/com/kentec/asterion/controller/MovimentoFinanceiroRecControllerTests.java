package br.com.kentec.asterion.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import br.com.kentec.asterion.DTO.MovimentoFinanceiroRecDTO;
import br.com.kentec.asterion.domain.MovimentoFinanceiroReceita;
import br.com.kentec.asterion.service.MovimentoFinanceiroRecService;

@ExtendWith(MockitoExtension.class)
class MovimentoFinanceiroRecControllerTests {

    @Mock
    private MovimentoFinanceiroRecService service;

    @InjectMocks
    private MovimentoFinanceiroRecController controller;

    @Test
    void listarTodasReceitasDeveRetornarReceitasDoServico() {
        List<MovimentoFinanceiroRecDTO> receitas = List.of(new MovimentoFinanceiroRecDTO());
        when(service.listarTodasReceitas()).thenReturn(receitas);

        var resposta = controller.listarTodasReceitas();

        assertEquals(HttpStatus.OK, resposta.getStatusCode());
        assertSame(receitas, resposta.getBody());
        verify(service).listarTodasReceitas();
    }

    @Test
    void pesquisaAvancadaDeveEncaminharPeriodoERetornarResultados() {
        String dataInicial = "2026-01-01";
        String dataFinal = "2026-01-31";
        List<MovimentoFinanceiroRecDTO> receitas = List.of(new MovimentoFinanceiroRecDTO());
        when(service.buscaAvancadaReceita(dataInicial, dataFinal)).thenReturn(receitas);

        var resposta = controller.pesquisaAvancada(dataInicial, dataFinal);

        assertEquals(HttpStatus.OK, resposta.getStatusCode());
        assertSame(receitas, resposta.getBody());
        verify(service).buscaAvancadaReceita(dataInicial, dataFinal);
    }

    @Test
    void cadastrarDeveEncaminharDtoERetornarReceitaSalva() {
        MovimentoFinanceiroRecDTO dto = new MovimentoFinanceiroRecDTO();
        dto.setNumeroDocumento("REC-123");
        dto.setValor(new BigDecimal("150.00"));
        MovimentoFinanceiroReceita receitaSalva = new MovimentoFinanceiroReceita();
        receitaSalva.setNumeroDocumento(dto.getNumeroDocumento());
        when(service.salvarReceita(dto)).thenReturn(receitaSalva);

        MovimentoFinanceiroReceita resposta = controller.cadastrar(dto);

        assertSame(receitaSalva, resposta);
        verify(service).salvarReceita(dto);
    }
}
