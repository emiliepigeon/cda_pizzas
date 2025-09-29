package com.example.cdapizzas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.cdapizzas.model.CommandeDetail;
import com.example.cdapizzas.repository.CommandeDetailRepository;

/**
 * Service métier pour gérer les détails des commandes.
 */
@Service
public class CommandeDetailService {

    @Autowired
    private CommandeDetailRepository commandeDetailRepository;

    public List<CommandeDetail> getAllDetails() {
        return commandeDetailRepository.findAll();
    }

    public Optional<CommandeDetail> getDetailById(Integer id) {
        return commandeDetailRepository.findById(id);
    }

    public CommandeDetail saveDetail(CommandeDetail detail) {
        return commandeDetailRepository.save(detail);
    }

    public void deleteDetail(Integer id) {
        commandeDetailRepository.deleteById(id);
    }
}