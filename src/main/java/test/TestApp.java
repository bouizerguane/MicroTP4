package test;

import config.AppConfig;
import dao.IDao;
import dao.MachineDaoImpl;
import dao.SalleDaoImpl;
import entities.Machine;
import entities.Salle;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Date;


public class TestApp {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        IDao<Machine> machineDao = (IDao<Machine>) context.getBean("machineDaoImpl");
        IDao<Salle> salleDao = (IDao<Salle>) context.getBean("salleDaoImpl");

        Salle s1 = new Salle("Salle A");
        Salle s2 = new Salle("Salle B");
        salleDao.create(s1);
        salleDao.create(s2);

        Machine m1 = new Machine("HP-123", new Date());
        m1.setSalle(s1);

        Machine m2 = new Machine("DELL-456", new Date());
        m2.setSalle(s1);

        Machine m3 = new Machine("LENOVO-789", new Date());
        m3.setSalle(s2);

        machineDao.create(m1);
        machineDao.create(m2);
        machineDao.create(m3);

        // --- Vérification ---
        System.out.println("---- Liste de toutes les machines ----");
        for (Machine m : machineDao.findAll()) {
            System.out.println(m.getRef() + " - Salle: " + m.getSalle().getNom());
        }

        System.out.println("\n---- Machines par salle ----");
        Salle salleFromDb = salleDao.findById(s1.getId());
        System.out.println("Machines dans la " + salleFromDb.getNom() + ":");
        for (Machine machine : salleFromDb.getMachines()) {
            System.out.println("  -> " + machine.getRef());
        }
    }
}