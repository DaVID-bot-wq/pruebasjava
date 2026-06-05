package com.proyecto.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.proyecto.model.Contact;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ContactPersistence {
    private final static String FILE_PATH = "contacts.json";
    private final static Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public void save(List<Contact> contacts){
        try(FileWriter writer = new FileWriter(FILE_PATH)){
            gson.toJson(contacts, writer);
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
    public List<Contact> load() {
                try(FileReader reader = new FileReader(FILE_PATH)){
                    Type list = new TypeToken<List<Contact>>(){}.getType();
                    List<Contact> lista = gson.fromJson(reader, list);
                    return lista;
                }
        catch (IOException e){
            System.out.println(e.getMessage());
        } return new ArrayList<>();//en caso de que no devuelva nada

    }
}
