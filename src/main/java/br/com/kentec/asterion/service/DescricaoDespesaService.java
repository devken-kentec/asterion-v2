package br.com.kentec.asterion.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.kentec.asterion.domain.DescricaoDespesa;
import br.com.kentec.asterion.repository.DescricaoDespesaRepository;

@Service
public class DescricaoDespesaService {
	
	@Autowired
	private DescricaoDespesaRepository ddr;
	
	public Iterable<DescricaoDespesa> comboDespesa(){
		return ddr.comboDespesa();
	}
	
	public Optional<DescricaoDespesa> descricaoDespesaById(Long id){
		return ddr.findById(id);
	}
	
	public void salvarDescricaoDespesa(DescricaoDespesa descricaoDespesa) {
		ddr.save(descricaoDespesa);
	}
	
	public void alterarDescricaoDespesa(DescricaoDespesa descricaoDespesa) {
		Optional<DescricaoDespesa> despesa = ddr.findById(descricaoDespesa.getId());
		if(despesa.isPresent()) {
			ddr.save(descricaoDespesa);
		}
	}
	
	public void inativarDescricaoDespesa(Long id) {
		Optional<DescricaoDespesa> despesa = ddr.findById(id);
		if(despesa.isPresent()) {
			despesa.get().setStatus("Inativo");
			ddr.save(despesa.get());
		}
	}
}
