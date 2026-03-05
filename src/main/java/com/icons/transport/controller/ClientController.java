package com.icons.transport.controller;

import com.icons.transport.entity.Client;
import com.icons.transport.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    @Autowired
    private final ClientService clientService;

    @PostMapping
    public Client saveClient(@RequestBody Client client){

        return clientService.saveClient(client);
    }

    @GetMapping
    public List<Client> getAllClients(){

        return clientService.getAllClients();
    }

    @GetMapping("/{id}")
    public Client getClientById(@PathVariable Long id){

        return clientService.getClientById(id);
    }
    @PutMapping("/{id}")
    public Client updateClient(@PathVariable Long id,
                               @RequestBody Client client){

        return clientService.updateClient(id, client);
    }


    @DeleteMapping("/{id}")
    public String deleteClient(@PathVariable Long id){

        clientService.deleteClient(id);

        return "Client Deleted Successfully";
    }
}


