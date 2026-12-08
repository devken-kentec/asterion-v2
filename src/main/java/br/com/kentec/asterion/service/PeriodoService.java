package br.com.kentec.asterion.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.kentec.asterion.domain.Periodo;
import br.com.kentec.asterion.repository.PeriodoRepository;

@Service
public class PeriodoService {
	
	@Autowired
	private PeriodoRepository pr;
	
	public Optional<Periodo> periodoById(Long id){
		return pr.findById(id);
	}
	
	public Iterable<Periodo> periodoVigente(){
		return pr.periodoVigente();
	}
	
	public Iterable<Periodo> todosPeriodos(){
		return pr.findAll();
	}
	
	public void salvarPeriodo(Periodo periodo) {
		pr.save(periodo);
	}
	
	public void alterarPeriodo(Periodo periodo) {
		Optional<Periodo> per = pr.findById(periodo.getId());
		if(per.isPresent()) {
			pr.save(periodo);
		}	
	}
	
	public void inativarPeriodo(Long id) {
		Optional<Periodo> per = pr.findById(id);
		if(per.isPresent()) {
			per.get().setStatus("Inativo");
			pr.save(per.get());
		}	
	}
}
