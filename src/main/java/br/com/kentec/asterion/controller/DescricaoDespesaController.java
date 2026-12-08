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

import br.com.kentec.asterion.domain.DescricaoDespesa;
import br.com.kentec.asterion.service.DescricaoDespesaService;

@RestController
@CrossOrigin(origins = "${origin.cors.url}", maxAge = 3600)
@RequestMapping("/asterion/api/v1/descricaoDespesa")
public class DescricaoDespesaController {
	
	@Autowired
	private DescricaoDespesaService dds;
	
	@GetMapping("/despesaAtiva")
	public ResponseEntity<Iterable<DescricaoDespesa>> comboDespesa(){
		return ResponseEntity.ok(dds.comboDespesa());
	}
	
	@GetMapping("/editarDespesa/{id}")
	public ResponseEntity<Optional<DescricaoDespesa>> descricaoDespesaById(@PathVariable("id") Long id){
		return ResponseEntity.ok(dds.descricaoDespesaById(id));
	}
	
	@PostMapping()
	@ResponseStatus(HttpStatus.CREATED)
	public void salvarDescricaoDespesa(@RequestBody DescricaoDespesa descricaoDespesa) {
		dds.salvarDescricaoDespesa(descricaoDespesa);
	}
	
	@PutMapping()
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void alterarDescricaoDespesa(@RequestBody DescricaoDespesa descricaoDespesa) {
		dds.alterarDescricaoDespesa(descricaoDespesa);
	}
	
	@DeleteMapping("/inativarDespesa/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void inativarDescricaoDespesa(@PathVariable("id") Long id) {
		dds.inativarDescricaoDespesa(id);
	}
}
