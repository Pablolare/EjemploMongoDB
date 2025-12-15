package org.example;


import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

public class Main {
     void main() {
        String uri="mongodb://localhost:27017";
        try(MongoClient mongoClient = MongoClients.create(uri)){
            System.out.println("conexion realizada");
            MongoDatabase database = mongoClient.getDatabase("pacientes");
            MongoCollection<Document> collection = database.getCollection(database.getName());
            //insertarPacientes(collection);
            //eliminarPacientes(collection);
            //leerTodos(collection);
            modificarPaciente(collection);
        } catch (Exception e) {
            throw new RuntimeException();
        }
    }

    public void leerTodos(MongoCollection<Document> mc){
        for (Document document : mc.find()) {
            System.out.println(document.toJson());
        }
    }

    public void leerPorId(MongoCollection<Document> mc){
         Document document = mc.find(new Document("name", "Abaskal")).first();
         System.out.println(document.toJson());
    }

    public void insertarPacientes(MongoCollection<Document> mc) {
        Document document = new Document("name", "Abaskal").append("age", 67);
        mc.insertOne(document);
    }

    public void modificarPaciente(MongoCollection<Document> mc) {
         mc.updateOne(new Document("name", "Santiago Segura"), new Document("$set", new Document("age", 98)));
    }

    public void eliminarPacientes(MongoCollection<Document> mc) {
        mc.deleteOne(new Document("name", "Abaskal"));
    }
}