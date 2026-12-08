package br.com.kentec.asterion.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.kentec.asterion.domain.DescricaoReceita;
import br.com.kentec.asterion.service.DescricaoReceitaService;

@RestController
@CrossOrigin(origins = "${origin.cors.url}", maxAge = 3600)
@RequestMapping("/asterion/api/v1/descricaoReceita")
public class DescricaoReceitaController {
	
	@Autowired
	private DescricaoReceitaService drs;
	
	@GetMapping("/receitaAtiva")
	public ResponseEntity<Iterable<DescricaoReceita>> comboReceita(){
		return ResponseEntity.ok(drs.comboReceita());
	}
	
	@GetMapping("/editarReceita/{id}")
	public ResponseEntity<Optional<DescricaoReceita>> descricaoReceitaById(@PathVariable("id") Long id){
		return ResponseEntity.ok(drs.descricaoReceitaById(id));
	}
	
	@PostMapping()
	@ResponseStatus(HttpStatus.CREATED)
	public void salvarDescricaoReceita(@RequestBody DescricaoReceita descricaoReceita) {
		drs.salvarDescricaoReceita(descricaoReceita);
	}
	
	@PutMapping()
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void alterarDescricaoReceita(@RequestBody DescricaoReceita descricaoReceita) {
		drs.alterarDescricaoReceita(descricaoReceita);
	}
	
	@DeleteMapping("/inativarReceita/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void inativarDescricaoReceita(@PathVariable("id") Long id) {
		drs.inativarDescricaoReceita(id);
	}
}
