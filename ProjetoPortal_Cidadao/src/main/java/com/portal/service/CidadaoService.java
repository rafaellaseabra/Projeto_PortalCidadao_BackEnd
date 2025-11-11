package com.portal.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portal.entity.Cidadao;
import com.portal.repository.CidadaoRepository;


@Service
public class CidadaoService {

private final CidadaoRepository cidadaoRepository;
	
	@Autowired
	 public CidadaoService(CidadaoRepository produtoRepository) {
	        this.cidadaoRepository = produtoRepository;
	    }
	 
	  public List <Cidadao> getAllCidadao(){
	    	return cidadaoRepository.findAll();
	    }
	  
	    public Cidadao getCidadaoById(Long id) {
	        Optional<Cidadao> cidadao = cidadaoRepository.findById(id);
	    	return cidadao.orElse(null);
	    }
	    public Cidadao salvarCidadao(Cidadao cidadao) {
	        return cidadaoRepository.save(cidadao);
	    }
	    
	    public Cidadao updateCidadao(Long id,Cidadao updatedCidadao) {
	    	Optional<Cidadao> existingCidadao = cidadaoRepository.findById(id);
	    	if (existingCidadao.isPresent()) {
	    		updatedCidadao.setId(id);
	    		return cidadaoRepository.save(updatedCidadao);
	    	}
	    	return null;
	    }
	    
	    public boolean deleteCidadao(Long id) {
		      Optional<Cidadao> existingCidadao = cidadaoRepository.findById(id);
		      if (existingCidadao.isPresent()) {
		    	 cidadaoRepository.deleteById(id);
		    	  return true;
		      }
		      return false;
		      
		    }
	    
}
