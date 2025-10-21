package dao;

import entities.Machine;
import org.springframework.stereotype.Repository;

@Repository
public class MachineDaoImpl extends GenericDaoImpl<Machine> {

    public MachineDaoImpl() {
        super(Machine.class);
    }
}
