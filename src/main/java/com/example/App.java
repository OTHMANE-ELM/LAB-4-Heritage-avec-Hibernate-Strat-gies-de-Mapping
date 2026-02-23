package com.example;

import com.example.model.joined.Developpeur;
import com.example.model.joined.Employe;
import com.example.model.joined.Manager;
import com.example.model.singletable.Moto;
import com.example.model.singletable.Vehicule;
import com.example.model.singletable.Voiture;
import com.example.model.tableperclass.Electronique;
import com.example.model.tableperclass.Livre;
import com.example.model.tableperclass.Produit;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.time.LocalDate;
import java.util.List;

public class App {

    public static void main(String[] args) {

        // initialisation hibernate
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("hibernate-inheritance");

        try {

            System.out.println("test single table");
            runSingle(factory);

            System.out.println("test joined");
            runJoined(factory);

            System.out.println("test table per class");
            runTPC(factory);

        } finally {
            factory.close();
        }
    }

    private static void runSingle(EntityManagerFactory factory) {

        EntityManager em = factory.createEntityManager();

        try {
            em.getTransaction().begin();

            // creation vehicules

            Voiture v1 = new Voiture(
                    "Dacia", "Sandero", LocalDate.of(2020, 1, 10), 12000.0,
                    5, true, "Essence"
            );

            Voiture v2 = new Voiture(
                    "Clio", "4", LocalDate.of(2019, 4, 15), 11000.0,
                    5, true, "Diesel"
            );

            Moto m1 = new Moto(
                    "YAMAHA", "NEO'S", LocalDate.of(2022, 3, 5), 9000.0,
                    500, "Manuelle"
            );

            em.persist(v1);
            em.persist(v2);
            em.persist(m1);

            em.getTransaction().commit();

            System.out.println("vehicules enregistres");

            em.clear();

            // requete sur classe mere
            List<Vehicule> listVehicules =
                    em.createQuery("select v from Vehicule v", Vehicule.class)
                            .getResultList();

            listVehicules.forEach(System.out::println);

            // requete voitures
            List<Voiture> listVoitures =
                    em.createQuery("select v from Voiture v", Voiture.class)
                            .getResultList();

            listVoitures.forEach(System.out::println);

            // requete motos
            List<Moto> listMotos =
                    em.createQuery("select m from Moto m", Moto.class)
                            .getResultList();

            listMotos.forEach(System.out::println);

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
        }
    }

    private static void runJoined(EntityManagerFactory factory) {

        EntityManager em = factory.createEntityManager();

        try {
            em.getTransaction().begin();

            // creation employes

            Developpeur d1 = new Developpeur(
                    "OTHMANE", "Ali", "aliothmane.dev@test.com", LocalDate.of(2020, 2, 1),
                    "Java", "Backend", 3
            );

            Developpeur d2 = new Developpeur(
                    "FATI", "Lina", "linafati.dev@test.com", LocalDate.of(2021, 6, 12),
                    "REACT", "Frontend", 2
            );

            Manager m1 = new Manager(
                    "Mohammed", "Othmane", "omohammed.manager@test.com", LocalDate.of(2018, 5, 20),
                    "IT", 6, 5500.0
            );

            em.persist(d1);
            em.persist(d2);
            em.persist(m1);

            em.getTransaction().commit();

            System.out.println("employes ajoutes");

            em.clear();

            List<Employe> listEmp =
                    em.createQuery("select e from Employe e", Employe.class)
                            .getResultList();

            listEmp.forEach(System.out::println);

            List<Developpeur> listDev =
                    em.createQuery("select d from Developpeur d", Developpeur.class)
                            .getResultList();

            listDev.forEach(System.out::println);

            List<Manager> listManager =
                    em.createQuery("select m from Manager m", Manager.class)
                            .getResultList();

            listManager.forEach(System.out::println);

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
        }
    }

    private static void runTPC(EntityManagerFactory factory) {

        EntityManager em = factory.createEntityManager();

        try {
            em.getTransaction().begin();

            // creation produits

            Livre l1 = new Livre(
                    "HTLAGI10D", 20.0, "livre pour debutant",
                    "Auteur Anglais", "443355435", 300, "Edition 2026"
            );

            Livre l2 = new Livre(
                    "DEV TECH", 28.0, "it book",
                    "Auteur Marocain", "0909009009", 400, "Edition 2020"
            );

            Electronique e1 = new Electronique(
                    "PS5", 1000.0, "SONY PLAY STATION",
                    "SONY", "SLIM", 12, "100 Video game"
            );

            em.persist(l1);
            em.persist(l2);
            em.persist(e1);

            em.getTransaction().commit();

            System.out.println("produits ajoutes");

            em.clear();

            List<Produit> listProd =
                    em.createQuery("select p from Produit p", Produit.class)
                            .getResultList();

            listProd.forEach(System.out::println);

            List<Livre> listLivres =
                    em.createQuery("select l from Livre l", Livre.class)
                            .getResultList();

            listLivres.forEach(System.out::println);

            List<Electronique> listElec =
                    em.createQuery("select e from Electronique e", Electronique.class)
                            .getResultList();

            listElec.forEach(System.out::println);

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
        }
    }
}