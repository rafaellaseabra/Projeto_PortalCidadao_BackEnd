package com.portal.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portal.entity.Suporte;
import com.portal.repository.SuporteRepository;


@Service
public class SuporteService {
	
private final SuporteRepository suporteRepository;
	
	@Autowired
	 public SuporteService(SuporteRepository suporteRepository) {
	        this.suporteRepository = suporteRepository;
	    }
	 
	  public List <Suporte> getAllSuporte(){
	    	return suporteRepository.findAll();
	    }
	  
	    public Suporte getSuporteById(Long id) {
	        Optional<Suporte> suporte = suporteRepository.findById(id);
	    	return suporte.orElse(null);
	    }
	    public Suporte salvarSuporte(Suporte suporte) {
	        return suporteRepository.save(suporte);
	    }
	    
	    public Suporte updateSuporte(Long id,Suporte updatedSuporte) {
	    	Optional<Suporte> existingSuporte = suporteRepository.findById(id);
	    	if (existingSuporte.isPresent()) {
	    		updatedSuporte.setId(id);
	    		return suporteRepository.save(updatedSuporte);
	    	}
	    	return null;
	    }
	    
	    public boolean deleteSuporte(Long id) {
		      Optional<Suporte> existingSuporte = suporteRepository.findById(id);
		      if (existingSuporte.isPresent()) {
		    	 suporteRepository.deleteById(id);
		    	  return true;
		      }
		      return false;
		      
		    }
	    

}
