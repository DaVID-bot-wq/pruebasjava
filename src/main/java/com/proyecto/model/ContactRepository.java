package com.proyecto.model;

import com.proyecto.excepciones.ContactException;
import com.proyecto.persistence.ContactPersistence;

import java.util.ArrayList;
import java.util.List;

public class ContactRepository {
        private ContactPersistence contactPersistence = new ContactPersistence();
        private List<Contact> contacts;

        /*
        save(Contact)
findByPhone(String)
findAll()
remove(String)
findIndexByPhone(String)
updateContact(Contact)
findByCategory(String)
         */
    public ContactRepository(){
         contacts = contactPersistence.load();
    }

    public void save(Contact contact) throws ContactException{
        if(contact==null)
            throw new ContactException("el contacto no puede estar nulo ");
        contacts.add(contact);
    }
    public Contact findByPhone(String telefono){
        for (int i = 0; i < contacts.size(); i ++){
            if(contacts.get(i).getTelefono().equals(telefono)){
                return contacts.get(i);
            }
        }return null;
    }
    public List<Contact> findAll() {
        for (Contact contacts1 : contacts) {
            System.out.println(contacts1);
        }
        return contacts;
    }

        public void remove( Contact contact) throws ContactException{
        if(contact==null)
            throw new ContactException("el contacto no puede estar nulo ");
             contacts.remove(contact);
        }
            public int findIndexByPhone(String telefono) {
                for (int i = 0; i < contacts.size(); i++) {
                    if (contacts.get(i).getTelefono().equals(telefono)) {
                        return i;
                    }

                }return -1;
            }

            public void updatePhone(Contact contact){
                contacts.set(findIndexByPhone(contact.getTelefono()), contact);
            }
    public List<Contact> findByCategory(String categoria){
        List<Contact> resultado = new ArrayList<>();
        for (Contact contact : contacts){
            if(contact.getCategoria().equals(categoria)){
                resultado.add(contact);
            }
        }
        return resultado;
    }
}
