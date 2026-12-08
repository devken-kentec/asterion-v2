package br.com.kentec.asterion.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.kentec.asterion.DTO.MovimentoFinanceiroRecDTO;
import br.com.kentec.asterion.domain.Carteira;
import br.com.kentec.asterion.domain.DescricaoReceita;
import br.com.kentec.asterion.domain.MovimentoFinanceiroReceita;
import br.com.kentec.asterion.domain.Periodo;
import br.com.kentec.asterion.domain.User;
import br.com.kentec.asterion.repository.CarteiraRepository;
import br.com.kentec.asterion.repository.DescricaoReceitaRepository;
import br.com.kentec.asterion.repository.MovimentoFinanceiroRecRepository;
import br.com.kentec.asterion.repository.PeriodoRepository;
import br.com.kentec.asterion.repository.UserReposiroty;

@ExtendWith(MockitoExtension.class)
class MovimentoFinanceiroRecServiceTests {

    @Mock
    private UserReposiroty userRepository;

    @Mock
    private PeriodoRepository periodoRepository;

    @Mock
    private DescricaoReceitaRepository descricaoReceitaRepository;

    @Mock
    private MovimentoFinanceiroRecRepository movimentoRepository;

    @Mock
    private CarteiraRepository carteiraRepository;

    @InjectMocks
    private MovimentoFinanceiroRecService service;

    @Test
    void listarTodasReceitasConverteMovimentosEmDtos() {
        MovimentoFinanceiroReceita movimento = movimentoSalvo();
        when(movimentoRepository.findAll()).thenReturn(List.of(movimento));

        List<MovimentoFinanceiroRecDTO> resultado = service.listarTodasReceitas();

        assertEquals(1, resultado.size());
        assertEquals(10L, resultado.get(0).getId());
        assertEquals("NF-10", resultado.get(0).getNumeroDocumento());
        assertEquals(20L, resultado.get(0).getCarteiraId());
        assertEquals(30L, resultado.get(0).getUserId());
        assertEquals(40L, resultado.get(0).getPeriodoId());
        assertEquals(50L, resultado.get(0).getDescricaoReceitaId());
        assertEquals("Salário", resultado.get(0).getDescricaoReceita());
    }

    @Test
    void salvarReceitaPreencheRelacionamentosESalvaMovimento() {
        MovimentoFinanceiroRecDTO dto = novoDto();
        Carteira carteira = new Carteira();
        User user = new User();
        Periodo periodo = new Periodo();
        DescricaoReceita descricao = new DescricaoReceita();
        MovimentoFinanceiroReceita salvo = new MovimentoFinanceiroReceita();
        salvo.setId(10L);

        when(carteiraRepository.findById(20L)).thenReturn(Optional.of(carteira));
        when(userRepository.findById(30L)).thenReturn(Optional.of(user));
        when(periodoRepository.findById(40L)).thenReturn(Optional.of(periodo));
        when(descricaoReceitaRepository.findById(50L)).thenReturn(Optional.of(descricao));
        when(movimentoRepository.save(any(MovimentoFinanceiroReceita.class))).thenReturn(salvo);

        MovimentoFinanceiroReceita resultado = service.salvarReceita(dto);

        assertSame(salvo, resultado);
        org.mockito.ArgumentCaptor<MovimentoFinanceiroReceita> captor =
                org.mockito.ArgumentCaptor.forClass(MovimentoFinanceiroReceita.class);
        verify(movimentoRepository).save(captor.capture());
        MovimentoFinanceiroReceita enviado = captor.getValue();
        assertEquals("NF-10", enviado.getNumeroDocumento());
        assertEquals("2026-01-10", enviado.getDataReceita());
        assertEquals("2026-01-15", enviado.getDataRecebimento());
        assertEquals("Recebido", enviado.getStatusRecebimento());
        assertEquals("PIX", enviado.getTipoRecebimento());
        assertEquals("Transferência", enviado.getFormaRecebimento());
        assertEquals(new BigDecimal("1250.50"), enviado.getValor());
        assertEquals("Pagamento", enviado.getObservacao());
        assertEquals(Boolean.TRUE, enviado.getReceita());
        assertSame(carteira, enviado.getCarteira());
        assertSame(user, enviado.getUser());
        assertSame(periodo, enviado.getPeriodo());
        assertSame(descricao, enviado.getDescricaoReceita());
    }

    @Test
    void buscaAvancadaReceitaConsultaRepositorioEConverteResultado() {
        MovimentoFinanceiroReceita movimento = movimentoSalvo();
        when(movimentoRepository.buscaAvancadaReceita("2026-01-01", "2026-01-31"))
                .thenReturn(List.of(movimento));

        List<MovimentoFinanceiroRecDTO> resultado =
                service.buscaAvancadaReceita("2026-01-01", "2026-01-31");

        assertEquals(1, resultado.size());
        assertEquals("NF-10", resultado.get(0).getNumeroDocumento());
        verify(movimentoRepository).buscaAvancadaReceita("2026-01-01", "2026-01-31");
    }

    private MovimentoFinanceiroRecDTO novoDto() {
        MovimentoFinanceiroRecDTO dto = new MovimentoFinanceiroRecDTO();
        dto.setNumeroDocumento("NF-10");
        dto.setDataReceita("2026-01-10");
        dto.setDataRecebimento("2026-01-15");
        dto.setStatusRecebimento("Recebido");
        dto.setTipoRecebimento("PIX");
        dto.setFormaRecebimento("Transferência");
        dto.setValor(new BigDecimal("1250.50"));
        dto.setObservacao("Pagamento");
        dto.setReceita(Boolean.TRUE);
        dto.setCarteiraId(20L);
        dto.setUserId(30L);
        dto.setPeriodoId(40L);
        dto.setDescricaoReceitaId(50L);
        return dto;
    }

    private MovimentoFinanceiroReceita movimentoSalvo() {
        MovimentoFinanceiroReceita movimento = new MovimentoFinanceiroReceita();
        movimento.setId(10L);
        movimento.setNumeroDocumento("NF-10");
        movimento.setDataReceita("2026-01-10");
        movimento.setDataRecebimento("2026-01-15");
        movimento.setValor(new BigDecimal("1250.50"));

        Carteira carteira = new Carteira();
        carteira.setId(20L);
        User user = new User();
        user.setId(30L);
        Periodo periodo = new Periodo();
        periodo.setId(40L);
        DescricaoReceita descricao = new DescricaoReceita();
        descricao.setId(50L);
        descricao.setDescricao("Salário");

        movimento.setCarteira(carteira);
        movimento.setUser(user);
        movimento.setPeriodo(periodo);
        movimento.setDescricaoReceita(descricao);
        return movimento;
    }
}
