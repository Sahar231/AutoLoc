package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.Dto.ClientRequestDto;
import tn.esprit.autoloc.Dto.ClientResponseDto;

public interface IClientService {
    ClientResponseDto create(ClientRequestDto request);
    ClientResponseDto findResponseById(Long id);
    Client create(Client client);
    Client findById(Long id);
    List<Client> findAll();
    Client update(Long id, Client client);
    void deleteById(Long id);
}
