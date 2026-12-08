package br.com.kentec.asterion.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.kentec.asterion.domain.DescricaoReceita;
import br.com.kentec.asterion.repository.DescricaoReceitaRepository;

@Service
public class DescricaoReceitaService {
	
	@Autowired
	private DescricaoReceitaRepository drr;
	
	public Iterable<DescricaoReceita> comboReceita(){
		return drr.comboReceita();
	}
	
	public Optional<DescricaoReceita> descricaoReceitaById(Long id){
		return drr.findById(id);
	}
	
	public void salvarDescricaoReceita(DescricaoReceita descricaoReceita) {
		drr.save(descricaoReceita);
	}
	
	public void alterarDescricaoReceita(DescricaoReceita descricaoReceita) {
		Optional<DescricaoReceita> receita = drr.findById(descricaoReceita.getId());
		if(receita.isPresent()) {
			drr.save(descricaoReceita);
		}
	}
	
	public void inativarDescricaoReceita(Long id) {
		Optional<DescricaoReceita> receita = drr.findById(id);
		if(receita.isPresent()) {
			receita.get().setStatus("Inativo");
			drr.save(receita.get());
		}
	}
}
