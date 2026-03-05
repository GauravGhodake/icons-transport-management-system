package com.icons.transport.service;

import com.icons.transport.entity.Client;

import java.util.List;

public interface ClientService {
    //save client Data
    Client saveClient(Client client);
    //get all Client
    List<Client> getAllClients();

    // get client by id
    Client getClientById(Long id);

    //update  cilent
    Client updateClient(Long id, Client client);

    //Delete Client
    void deleteClient(Long id);


}
