package br.com.dio.dao;

import br.com.dio.exception.EmptyStorageException;
import br.com.dio.exception.UserNotFoundException;
import br.com.dio.model.userModel;

import java.util.ArrayList;
import java.util.List;


public class userDAO {
    private long nextId=1L;
    private final List<userModel> models= new ArrayList<>();


    public userModel save(final userModel model){
        model.setId(nextId++);
        models.add(model);
        return model;

    }
    public userModel update(final userModel model){
        var toUpdate = findById(model.getId());
        models.remove(toUpdate);
        models.add(model);
        return model;

    }
    public void delete(final long id){
        var toDelete = findById(id);
        models.remove(toDelete);
    }
    public userModel findById(final long id){
        verifyStorage();
        String message = String.format("Não existe usuário com o id %s cadastrado", id);
        return models.stream()
                .filter( u -> u.getId()==id)
                .findFirst()
                .orElseThrow(()-> new UserNotFoundException(message));
    }
    public List<userModel> findAll(){
        try{
            verifyStorage();
        } catch (EmptyStorageException ex) {
            ex.printStackTrace();
            result=new ArrayList<>();
        }
        return models;
    }
    private void verifyStorage(){
        if(models.isEmpty()){
            throw new EmptyStorageException ("Armazenamento vazio!");
        }
    }
}
