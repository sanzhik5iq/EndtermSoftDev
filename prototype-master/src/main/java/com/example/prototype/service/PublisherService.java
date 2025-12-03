package com.example.prototype.service;


import com.example.prototype.dto.PublisherDTO;

import java.util.List;

public interface PublisherService {
    List<PublisherDTO> getAll();
    PublisherDTO getById(Long id);
    PublisherDTO create(PublisherDTO publisherDTO);
    PublisherDTO update(Long id, PublisherDTO publisherDTO);
    void delete(Long id);
}

