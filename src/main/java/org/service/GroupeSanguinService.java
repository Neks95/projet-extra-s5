package org.service;


import org.model.GroupeSanguin;
import org.repository.GroupeSanguinRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupeSanguinService {

    private final GroupeSanguinRepository repository;

    public GroupeSanguinService(GroupeSanguinRepository repository) {
        this.repository = repository;
    }

    public List<GroupeSanguin> findAll() {
        return repository.findAll();
    }

    public GroupeSanguin findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Groupe sanguin introuvable : " + id));
    }

    public GroupeSanguin save(GroupeSanguin groupeSanguin) {
        return repository.save(groupeSanguin);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}