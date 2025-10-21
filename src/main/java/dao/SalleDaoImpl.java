package dao;

import entities.Salle;
import org.springframework.stereotype.Repository;

@Repository
public class SalleDaoImpl extends GenericDaoImpl<Salle>{

    public SalleDaoImpl() {
        super(Salle.class);
    }
}
